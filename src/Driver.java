import java.awt.FlowLayout;
import java.io.File;
import javax.swing.*;
import org.openstreetmap.gui.jmapviewer.JMapViewer;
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
    	frame.setSize(900,900);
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
        JCheckBox checkbox = new JCheckBox();
        panel.add(checkbox);
        checkbox.setText("Include Stops");
        checkbox.setVisible(true);
        
    	
        // ComboBox to pick animation time
        String[] animationTimes = {"Animation Times", "15", "30", "60"};
        JComboBox comboBox = new JComboBox<>(animationTimes);
        panel.add(comboBox);
        comboBox.setVisible(true);
    	
        // Add all to top panel
        
        // Set up mapViewer
        JMapViewer map = new JMapViewer();
        
        
        // Add listeners for GUI components
        

        // Set the map center and zoom level
        
        
    }
    
    // Animate the trip based on selections from the GUI components
    
}