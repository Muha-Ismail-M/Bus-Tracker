import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

/**
 * Author: Khalid
 * INFO
 * Majority of this class is created by Khalid Ben Zaid, areas which are created by other group members, they will be credited above them.
 * Segments of this class take reference from code provided by AI Language models such as ChatGPT and Google Gemini, areas which use such code will be indicated on the above/on the same line 
 * 
 * This class consists of the main JFrame for our project which users will view upon opening. This consists of navigation buttons, selecting user location, and intergration with other classes.
 * This class also contains usage of image icons, all of which have been created from scratch by Khalid Ben Zaid.
 * 
*/

public class InsideApp{

    public static String userLocation = ("Location Not Set"); //SETTING THIS STRING TO BE PUBLIC STATIC WAS PROVIDEDD TO ME BY GOOGLE GEMINI 1.5 FLASH
    public static boolean darkMode = false; //Credits to Ahmad

    public static void setTheme(boolean isDarkModeArg) { //Credits to Ahmad
        darkMode = isDarkModeArg;
    }

    /**
     * Constructor to initialize main frame which most other frames and panels are accessible from
     * Creates navigations for each panel through buttons
    */  
    public InsideApp() {

        //CREATING IMAGE ICONS
        ImageIcon homeIcon = new ImageIcon("homeIcon.png");
        ImageIcon scheduleIcon = new ImageIcon("scheduleIcon.png");
        ImageIcon settingsIcon = new ImageIcon("settingsIcon.png");
        ImageIcon logoHeader = new ImageIcon("logoHeader.png");
        ImageIcon locationIcon = new ImageIcon("locationIcon.png");
        ImageIcon routeIcon =  new ImageIcon("routeIcon.png");
        ImageIcon lightLogoHeader = new ImageIcon("logoHeaderLight.png");
   
        String[] locations = {"Bala drive to Goretti place", "Skibidi Avenue", "Ohio Block", "Aura Blvd ","Mississauga Rd","Weston Rd","Stephen Lewis SS","Pizza Pizza","Central Mall","Bank"}; //CREATES LIST OF ALL LOCATIONS

        //FRAME CREATION
        //Creates the main frame which will be used as the base for the application
        JFrame frame = new JFrame("Bus Tracker"); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setSize(360, 640); 
        frame.setLayout(new BorderLayout()); 
        frame.setResizable(false);

        //NORTH PANEL
        //Creates the north panel which will contain the location button and logo header
        JPanel northMenu = new JPanel();
        northMenu.setLayout(null);
        
        //if dark mode is enabled then change background color to black
        if (darkMode) {
            northMenu.setBackground(Color.black);
        } else {
            northMenu.setBackground(Color.white);
        }
        northMenu.setPreferredSize(new Dimension(60,60));
        northMenu.setOpaque(true);
        

        //SOUTH PANEL
        //Creates the south panel which will contain the navigation buttons
        JPanel southMenu = new JPanel();
        southMenu.setLayout(new GridLayout(1, 3));
        //if dark mode is enabled then change background color to black
        if (darkMode) {
            southMenu.setBackground(Color.black);
        } else {
            southMenu.setBackground(Color.white);
        }
        southMenu.setPreferredSize(new Dimension(112,70));

        //SCHEDULE PANEL
        //Creates a panel that will contain the schedule page (View Schedule.java class for more details)
        Schedule schedule = new Schedule(); //THIS LINE OF CODE WAS REFERENCED FROM A GOOGLE GEMINI 1.5 FLASH PROMPT, REFERENCE TO LINE 4 IN Schedule.java

        //MAP PANEL
        //Credits to Ismail
        Map mapPanel = new Map("MapTua.png"); 
        mapPanel.setPreferredSize(new Dimension(360, 640)); 

        //BUTTON CREATION
        //Creates the buttons for the navigation bar and location selector
        JButton homeButton = new JButton();
        JButton scheduleButton = new JButton();
        JButton settingsButton = new JButton();
        JButton locationButton = new JButton();
        JButton routeButton = new JButton();

        //LOGO LABEL CREATION
        //Creates and configures a label which will contain the logo header
        JLabel logo = new JLabel();
        logo.setIcon(logoHeader);
        logo.setBounds(75,5,360,50);
        logo.setVisible(true);
        
        JLabel lightLogo = new JLabel();
        lightLogo.setIcon(lightLogoHeader);
        lightLogo.setBounds(75,5,360,50);
        lightLogo.setVisible(true);
        


        //BUTTON SETTINGS
        //Configure the buttons to be the right colour, and image icon (and proper position for location button)

        //HOME BUTTON
        homeButton.setBorderPainted(false);
        //if dark mode is enabled then change background color to black
         if (darkMode) {
            homeButton.setBackground(Color.BLACK);
        } else {
            homeButton.setBackground(Color.WHITE);
        }
        homeButton.setIcon(homeIcon);

        //SCHEDULE BUTTON
        scheduleButton.setBorderPainted(false);
        //if dark mode is enabled then change background color to black
        if (darkMode) {
            scheduleButton.setBackground(Color.BLACK);
        } else {
            scheduleButton.setBackground(Color.WHITE);
        }
        scheduleButton.setIcon(scheduleIcon);

        //SETTINGS BUTTON
        settingsButton.setBorderPainted(false);
        //if dark mode is enabled then change background color to black
        if (darkMode) {
            settingsButton.setBackground(Color.BLACK);
        } else {
            settingsButton.setBackground(Color.WHITE);
        }
        settingsButton.setIcon(settingsIcon);

        //LOCATION BUTTON
        locationButton.setBorderPainted(false);    
        //if dark mode is enabled then change background color to gray
        if (darkMode) {
            locationButton.setBackground(Color.black);
        } else {
            locationButton.setBackground(Color.WHITE);
        }
        locationButton.setBounds(5,5,50,50);
        locationButton.setIcon(locationIcon);

        //ROUTE BUTTON
        routeButton.setBorderPainted(false);
        //if dark mode is enabled then change background color to gray
        if (darkMode) {
            routeButton.setBackground(Color.black);
        } else {
            routeButton.setBackground(Color.WHITE);
        }
        routeButton.setBounds(290,5,50,50);
        routeButton.setIcon(routeIcon);

        //ACTION LISTENERS BUTTONS
        //The listeners for the buttons that listen for when a button has been pressed, then displays correct information corresponding to button pressed

        //Listens for home button press
        homeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                schedule.setVisible(false);
                northMenu.setOpaque(false);
                locationButton.setVisible(true);
            }
        });

        //Listens for Schedule Button press
        scheduleButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                schedule.setVisible(true);
                locationButton.setVisible(false);
                northMenu.setOpaque(true);
                mapPanel.setVisible(false);
            }
        });

        //Listens for location button press
        //Prompts for changing user location upon press
        locationButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String newUserLocation = (String) JOptionPane.showInputDialog(null, "Choose an option:", "Select Your Location", JOptionPane.QUESTION_MESSAGE, null, locations, locations[0]); //THIS LINE OF CODE HAS BEEN CREATED BASED OFF A REFERENCE BY GOOGLE GEMINI 1.5 FLASH
                
                if (newUserLocation != null) { //THIS IF STATEMENT HAS BEEN CREATED BASED OFF CODE PROVIDED BY CHATGPT
                    InsideApp.userLocation = newUserLocation;
                    schedule.updateLocation();
                }
            }
        });

        routeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String setRoute = (String) JOptionPane.showInputDialog(null, "Choose an option:", "Select your Route", JOptionPane.QUESTION_MESSAGE, null, locations, locations[0]); //THIS LINE OF CODE HAS BEEN CREATED BASED OFF A REFERENCE BY GOOGLE GEMINI 1.5 FLASH
            }
        });


        // Action Listener for Settings Button
        // Credits to Ismail for adding Settings
        settingsButton.addActionListener(new ActionListener() {
        @Override
        public void actionPerformed(ActionEvent e) {
        // Open the Settings Window
        Settings.main(new String[0]);  // Call the main method of Settings to launch the Settings window
        frame.dispose(); //Credit to Ahmad
            }
        });

        //ADDING TO NORTH PANEL
        //Adds all needed items to north panel
        northMenu.add(locationButton);
        northMenu.add(routeButton);
        
        if (darkMode) {
            northMenu.add(lightLogo);
        }
        else {
            northMenu.add(logo);
        }

        //ADDING TO SOUTH PANEL
        //Adds all needed items to south panel
        southMenu.add(homeButton);
        southMenu.add(scheduleButton);
        southMenu.add(settingsButton);
        
        // Create a panel with CardLayout to switch between Map and Schedule
        //Credits to Ismail
        JPanel cardPanel = new JPanel();
        CardLayout cardLayout = new CardLayout();
        cardPanel.setLayout(cardLayout);

        // Add the Map and Schedule panels to the CardLayout (By Ismail)
        cardPanel.add(mapPanel, "Map");
        cardPanel.add(schedule, "Schedule");

        //ADDING TO FRAME
        //Adds all needed items to the main frame 
        frame.add(southMenu, BorderLayout.SOUTH);
        frame.add(northMenu, BorderLayout.NORTH);
        frame.add(cardPanel, BorderLayout.CENTER); // Add the card panel (with Map and Schedule) to the center (By Ismail)
        frame.setVisible(true);

        // Initially, show the map and hide the schedule
        cardLayout.show(cardPanel, "Map"); // (Provided by ChatGpt, promted by Ismail)
    }
}