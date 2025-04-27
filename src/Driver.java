import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.OsmTileLoader;
import org.openstreetmap.gui.jmapviewer.interfaces.MapMarker;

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
    private static int index = 0;

    static class LineDrawing extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(Color.RED);
            for (int i = 0; i < markerPath.size() - 1; i += 2) {
                if (i + 1 < markerPath.size()) {
                    Point p1 = map.getMapPosition(markerPath.get(i));
                    Point p2 = map.getMapPosition(markerPath.get(i + 1));
                    if (p1 != null && p2 != null) {
                        g.drawLine(p1.x, p1.y, p2.x, p2.y);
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
        String[] animationTimes = {"Animation Times", "15", "30", "60", "90"};
        JComboBox<String> comboBox = new JComboBox<>(animationTimes);
        panel.add(comboBox);
        frame.setVisible(true);

        // Add all to top panel
        frame.add(panel, BorderLayout.NORTH);

        // Set up mapViewer
        map.setTileLoader(new OsmTileLoader(map));
        frame.add(map, BorderLayout.CENTER);
        frame.setVisible(true);

        // Add listeners for GUI components
        try {
            raccoon = ImageIO.read(new File("raccoon.png"));
            if (raccoon == null) {
                JOptionPane.showMessageDialog(frame, "Error loading raccoon.png!", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                if (!movingPoints.isEmpty()) {
                    raccoonMarker = new IconMarker(new Coordinate(movingPoints.get(0).getLat(), movingPoints.get(0).getLon()), raccoon);
                    map.addMapMarker(raccoonMarker);
                    markerPath.add(raccoonMarker.getCoordinate());
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error loading raccoon.png!", "Error", JOptionPane.ERROR_MESSAGE);
        }
        
        map.addMapMarker(raccoonMarker);
        
       

        playButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                animationPlaying = !animationPlaying;
                if (animationPlaying) {
                    playButton.setText("Stop");
                    timer.start();
                } else {
                    playButton.setText("Play");
                    animationPlaying = false;
                    index = 0;
                    timer.stop();
                    raccoonMarker.setCoordinate(new Coordinate(movingPoints.get(0).getLat(),movingPoints.get(0).getLon()));
                    map.repaint();
                }
            }
        });

        // Set the map center and zoom level
        map.setDisplayPosition(new Coordinate(35.2, -106.4), 6);

        // Animate the trip based on selections from the GUI components
        timer = new Timer(10, new ActionListener() {
            ArrayList<TripPoint> drawPoints = movingPoints;
            Coordinate lastCoordinate = null;

            @Override
            public void actionPerformed(ActionEvent e) {
                if (animationPlaying && index < drawPoints.size()) {
                    TripPoint current = drawPoints.get(index);
                    Coordinate currentCoordinate = new Coordinate(current.getLat(), current.getLon());
                    raccoonMarker.setCoordinate(currentCoordinate);
                    map.repaint();
                    if (lastCoordinate != null) {
                        markerPath.add(lastCoordinate);
                        markerPath.add(currentCoordinate);
                    }
                    lastCoordinate = currentCoordinate;
                }

                LineDrawing lineDrawing = new LineDrawing();
                lineDrawing.repaint();
                index++;
            }
        });
        if(timer.isRunning()) {
        map.removeMapMarker(raccoonMarker);
        }
    }
    
}