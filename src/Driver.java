import java.awt.FlowLayout;
import java.io.File;
import javax.swing.*;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class Driver {
	
	// Declare class data
	

    public static void main(String[] args) throws FileNotFoundException, IOException {

    	// Read file and call stop detection
    	TripPoint.readFile("triplog.csv");
    	TripPoint.h1StopDetection();
    	TripPoint.h2StopDetection();
     
    	
    	// Set up frame, include your name in the title
    	JFrame frame = new JFrame();
    	frame.setTitle("Project 5 - Caydn Williams");
    	frame.setSize(500,500);
    	frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    	frame.setVisible(true);
        
        // Set up Panel for input selections
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        frame.add(panel);
        panel.setVisible(true);
    	
        // Play Button
        JButton playButton = new JButton();
        playButton.setText("Play");
        panel.add(playButton);
        playButton.setVisible(true);
        
        
    	
        // CheckBox to enable/disable stops
        
    	
        // ComboBox to pick animation time
        
    	
        // Add all to top panel
        
        
        // Set up mapViewer
        
        
        // Add listeners for GUI components
        

        // Set the map center and zoom level
        
        
    }
    
    // Animate the trip based on selections from the GUI components
    
}