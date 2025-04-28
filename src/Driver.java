import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.OsmTileLoader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class Driver extends TripPoint {

	// Declare class data
	static Image raccoon = null;
	static IconMarker raccoonMarker;
	static private ArrayList<Coordinate> markerPath = new ArrayList<>();
	public ArrayList<TripPoint> points = new ArrayList<TripPoint>();
	public static ArrayList<TripPoint> stopPoints = new ArrayList<TripPoint>();
	public static ArrayList<TripPoint> movingPoints = new ArrayList<TripPoint>();
	private static boolean animationPlaying = false;
	private static JMapViewer map = new JMapViewer();
	private static Timer timer;
	private static LineDrawing lineDrawing = new LineDrawing();
	private static int index = 0;
	private static Coordinate lastCoordinate = null;
	private static int timerTime;
	

	static class LineDrawing extends JPanel {
		private static final BasicStroke PATH_STROKE = new BasicStroke(3.0f);
		@Override
		protected void paintComponent(Graphics g) {
			Graphics2D g2 = (Graphics2D) g;
			g2.setColor(new Color(0, 0, 0, 0)); // Transparent black
			g2.fillRect(0, 0, getWidth(), getHeight()); // Fill the drawing area

			g2.setColor(Color.RED);
			g2.setStroke(PATH_STROKE);
			for (int i = 0; i < markerPath.size() - 1; i += 2) {
				if (i + 1 < markerPath.size()) {
					Point p1 = map.getMapPosition(markerPath.get(i));
					Point p2 = map.getMapPosition(markerPath.get(i + 1));
					if (p1 != null && p2 != null) {
						g2.drawLine(p1.x, p1.y, p2.x, p2.y);
					}
				}
			}
		}
	}

	public static void main(String[] args) throws FileNotFoundException, IOException {
		System.setProperty("http.agent", "Project5 - CaydnWilliams/1.0 (caydn.o.williams-1@ou.edu)");

		// Read file and call stop detection
		TripPoint.readFile("triplog.csv");
		TripPoint.h2StopDetection();
		movingPoints.addAll(getMovingTrip());

		// Set up frame, include your name in the title
		JFrame frame = new JFrame();
		frame.setTitle("Project 5 - Caydn Williams");
		frame.setSize(1300, 700);
		frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frame.setVisible(true);

		// Set up Panel for input selections
		JPanel panel = new JPanel();
		frame.add(panel);
		panel.setVisible(true);
		panel.setLayout(new FlowLayout());

		// Play Button
		JButton playButton = new JButton("Play");
		panel.add(playButton);

		// CheckBox to enable/disable stops
		JCheckBox checkbox = new JCheckBox();
		panel.add(checkbox);
		checkbox.setText("Include Stops");

		// ComboBox to pick animation time
		String[] animationTimes = {"15", "30", "60", "90"};
		JComboBox<String> comboBox = new JComboBox<>(animationTimes);
		panel.add(comboBox);
		frame.setVisible(true);

		// Add all to top panel
		frame.add(panel, BorderLayout.NORTH);

		// Set up mapViewer
		map.setTileLoader(new OsmTileLoader(map));
		map.add(lineDrawing);
		lineDrawing.setBounds(0, 0, frame.getWidth(), frame.getHeight());
		lineDrawing.setOpaque(false);
		frame.add(map, BorderLayout.CENTER);
		frame.setVisible(true);
		
		try {
			raccoon = ImageIO.read(new File("raccoon.png"));
			if (raccoon == null) {
				JOptionPane.showMessageDialog(frame, "Error loading raccoon.png!", "Error", JOptionPane.ERROR_MESSAGE);
			} else {
				if (!movingPoints.isEmpty()) {
					raccoonMarker = new IconMarker(new Coordinate(movingPoints.get(0).getLat(), movingPoints.get(0).getLon()), raccoon);
					map.addMapMarker(raccoonMarker);
					markerPath.add(raccoonMarker.getCoordinate());
					markerPath.add(raccoonMarker.getCoordinate());
				}
			}
		} catch (IOException e) {
			e.printStackTrace();
			JOptionPane.showMessageDialog(frame, "Error loading raccoon.png!", "Error", JOptionPane.ERROR_MESSAGE);
		}
		map.addMapMarker(raccoonMarker);

		// Add listeners for GUI components
		
		

		// Set the map center and zoom level
		map.setDisplayPosition(new Coordinate(35.2, -106.4), 6);

		// Animate the trip based on selections from the GUI components
		playButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                animationPlaying = !animationPlaying;
                String selected = comboBox.getSelectedItem().toString();

                if (animationPlaying) {
                    playButton.setText("Stop");
                    if (selected.equals("15")) {
                        timerTime = 16; // Convert to milliseconds per frame
                    } else if (selected.equals("30")) {
                        timerTime = 32;
                    } else if (selected.equals("60")) {
                        timerTime = 64;
                    } else if (selected.equals("90")) {
                        timerTime = 84;
                    } else {
                        timerTime = 10; // Default if "Animation Times" is selected
                    }

                    markerPath.clear();
                    if (!movingPoints.isEmpty() && raccoonMarker != null) {
                        markerPath.add(raccoonMarker.getCoordinate());
                        markerPath.add(raccoonMarker.getCoordinate());
                    }
                    lastCoordinate = null;

                    // Create a new Timer with the updated timerTime
                    timer = new Timer(timerTime, new ActionListener() {
                        ArrayList<TripPoint> drawPoints = movingPoints;

                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (animationPlaying && index < drawPoints.size()) {
                                TripPoint current = drawPoints.get(index);
                                Coordinate currentCoordinate = new Coordinate(current.getLat(), current.getLon());
                                if (raccoonMarker != null) {
                                    raccoonMarker.setCoordinate(currentCoordinate);
                                    map.repaint();
                                }
                                if (lastCoordinate != null) {
                                    markerPath.add(lastCoordinate);
                                    markerPath.add(currentCoordinate);
                                }
                                lastCoordinate = currentCoordinate;

                                lineDrawing.repaint();
                                index++;
                            } else {
                                if (animationPlaying) {
                                    animationPlaying = false;
                                    playButton.setText("Play");
                                }
                            }
                        }
                    });
                    timer.start();

                } else {
                    playButton.setText("Play");
                    animationPlaying = false;
                    index = 0;
                    if (timer != null && timer.isRunning()) {
                        timer.stop();
                    }
                    markerPath.clear();
                    lineDrawing.repaint();
                    lastCoordinate = null;
                    if (!movingPoints.isEmpty() && raccoonMarker != null) {
                        raccoonMarker.setCoordinate(new Coordinate(movingPoints.get(0).getLat(), movingPoints.get(0).getLon()));
                        map.repaint();
                    }
                }
            }
        });
	}

}