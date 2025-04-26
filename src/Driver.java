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
    public ArrayList<TripPoint> points = new ArrayList<TripPoint>();
    public static ArrayList<TripPoint> stopPoints = new ArrayList<TripPoint>();
    public static ArrayList<TripPoint> movingPoints = new ArrayList<TripPoint>();
    private static boolean animationPlaying = false;

    public static void main(String[] args) throws FileNotFoundException, IOException {
    	System.setProperty("http.agent", "Project5 - CaydnWilliams/1.0 (caydn.o.williams-1@ou.edu)");
    	

    	// Read file and call stop detection
    	TripPoint.readFile("triplog.csv");
    	TripPoint.h2StopDetection();
    	movingPoints.addAll(getMovingTrip());
    	
    	
    	
     
    	
    	// Set up frame, include your name in the title
    	JFrame frame = new JFrame();
    	frame.setTitle("Project 5 - Caydn Williams");
    	frame.setSize(1300,700);
    	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	frame.setVisible(true);
        
        // Set up Panel for input selections
        JPanel panel = new JPanel();
        frame.add(panel);
        panel.setVisible(true);
        panel.setLayout(new FlowLayout());
    	
        // Play Button
        JButton playButton = new JButton();
        playButton.setText("Play");
        panel.add(playButton);
 
        
    	
        // CheckBox to enable/disable stops
        JCheckBox checkbox = new JCheckBox();
        panel.add(checkbox);
        checkbox.setText("Include Stops");
        
        
    	
        // ComboBox to pick animation time
        String[] animationTimes = {"Animation Times", "15", "30", "60","90"};
        JComboBox<String> comboBox = new JComboBox<>(animationTimes);
        panel.add(comboBox);
        frame.setVisible(true);
           
    	
        // Add all to top panel
        frame.add(panel, BorderLayout.NORTH);
        
     
        // Set up mapViewer
        JMapViewer map = new JMapViewer();
        map.setTileLoader(new OsmTileLoader(map));
       
        frame.add(map, BorderLayout.CENTER);
        
        
        frame.setVisible(true);
        
        
       
        
        // Add listeners for GUI components
        playButton.addActionListener(new ActionListener()     //Important
    			{
    			public void actionPerformed(ActionEvent e) 
    			      {
    			
					if(!animationPlaying) {
					animationPlaying = true;
    				if(!checkbox.isSelected()) {
    					for (TripPoint point : movingPoints) {
    			        	map.addMapMarker(new org.openstreetmap.gui.jmapviewer.MapMarkerDot(Color.BLUE, point.getLat(), point.getLon()));
    						playButton.setText("Reset");
    						playButton.setBackground(Color.GREEN);
    					}
    				}
    				else { 
    				animationPlaying = false;
    	            playButton.setText("Play");
    	            playButton.setBackground(null); // Reset background color
    	   
    				}
    			
    			      }
    			      }
    			});
        playButton.addActionListener(new ActionListener()
        		{
        	public void actionPerformed(ActionEvent c) {
        		if(!animationPlaying) {
        			if(checkbox.isSelected()) {
        				map.addMapMarker(new IconMarker(new Coordinate(movingPoints.get(0).getLat(),movingPoints.get(0).getLon()), raccoon));
    					for (TripPoint point : stopPoints) {
    			        	map.addMapMarker(new org.openstreetmap.gui.jmapviewer.MapMarkerDot(Color.BLUE, point.getLat(), point.getLon()));
    			        }
        				}
        			}
        		
        	}
        	
        	
        		});

        // Set the map center and zoom level
        map.setDisplayPosition(new Coordinate(35.2, -106.4), 6);
    
    // Animate the trip based on selections from the GUI components
        try {
            raccoon = ImageIO.read(new File("raccoon.png"));
            if (raccoon == null) {
                JOptionPane.showMessageDialog(frame, "Error loading raccoon.png!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } catch (IOException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(frame, "Error loading raccoon.png!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    map.addMapMarker(new IconMarker(new Coordinate(movingPoints.get(0).getLat(),movingPoints.get(0).getLon()), raccoon));
    
    } 
   
}