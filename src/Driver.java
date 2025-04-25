import java.awt.FlowLayout;
import javax.swing.*;
import java.awt.*;
import org.openstreetmap.gui.jmapviewer.Coordinate;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
import org.openstreetmap.gui.jmapviewer.OsmTileLoader;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;


public class Driver extends TripPoint {
	
	// Declare class data
    public ArrayList<TripPoint> points = new ArrayList<TripPoint>();
    public static ArrayList<TripPoint> stopPoints = new ArrayList<TripPoint>();
    public static ArrayList<TripPoint> movingPoints = new ArrayList<TripPoint>();

    public static void main(String[] args) throws FileNotFoundException, IOException {
    	System.setProperty("http.agent", "Project5 - CaydnWilliams/1.0 (caydn.o.williams-1@ou.edu)");

    	// Read file and call stop detection
    	TripPoint.readFile("triplog.csv");
    	TripPoint.h2StopDetection();
    	movingPoints.addAll(getMovingTrip());
    	stopPoints.addAll(stopPoints);
    	
     
    	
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
        String[] animationTimes = {"Animation Times", "15", "30", "60"};
        JComboBox<String> comboBox = new JComboBox<>(animationTimes);
        panel.add(comboBox);
        frame.setVisible(true);
           
    	
        // Add all to top panel
        frame.add(panel, BorderLayout.NORTH);
        
     
        // Set up mapViewer
        JMapViewer map = new JMapViewer();
        map.setTileLoader(new OsmTileLoader(map));
        map.setDisplayPosition(new Coordinate(35.2, -97.4), 10);
        frame.add(map, BorderLayout.CENTER);
        frame.setVisible(true);
       
        
        // Add listeners for GUI components
        

        // Set the map center and zoom level
        
        
    }
    
    // Animate the trip based on selections from the GUI components
    
}