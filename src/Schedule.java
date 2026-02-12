import java.awt.*;
import javax.swing.*;

/**
 * INFO
 * Majority of this class is created by Khalid Ben Zaid, areas which are created by other group members, they will be credited above them.
 * Segments of this class take reference from code provided by AI Language models such as ChatGPT and Google Gemini, areas which use such code will be indicated on the above/on the same line 
 * 
 * This class consists of the Schedule for our project which users will be able to view and see when busses arrive at different stops
 * This class also contains usage of image icons, all of which have been created from scratch by Khalid Ben Zaid.
 * 
*/

public class Schedule extends JPanel{ //EXTENDING JPANEL WAS REFERENCED FROM GOOGLE GEMINI 1.5 FLASH

    public static JLabel currentLocation = new JLabel();
    public static boolean darkMode = Settings.getPrivateDark();

    /**
     * This method contains all the elements related to the Schedule
     */
    public static void setTheme(boolean isDarkModeArg) { //Credits to Ahmad
        darkMode = isDarkModeArg;
    }

    public Schedule(){

        ImageIcon scheduleChart = new ImageIcon("ScheduleChart.png");
        ImageIcon scheduleChartDark = new ImageIcon("ScheduleChartDark.png");
        
        //CREATING PANEL
        setLayout(null);
        if (darkMode) {
            setBackground(new Color(20, 20, 20));
        }
        else {
            setBackground(new Color(240, 240, 240));
        }
        setVisible(false);

        //CREATING LABELS    
        JLabel Title = new JLabel();
        JLabel Chart = new JLabel();

        //CHART LABEL CONFIGURATION
        if (darkMode) {
            Chart.setIcon(scheduleChartDark);
        }
        else {
            Chart.setIcon(scheduleChart);
        }
        Chart.setBounds(30, 60, 360, 400);

        //TITLE LABEL CONFIGURATION
        Title.setText("BUS SCHEDULE");
        Title.setFont(new Font("Verdana",Font.BOLD,25));
        Title.setBounds(0, 0, 350, 30);
        Title.setHorizontalAlignment(JLabel.CENTER);
        Title.setVerticalAlignment(JLabel.TOP);
        Title.setVisible(true);
        if (darkMode) {
            Title.setForeground(Color.WHITE);
        }
        else {
            Title.setForeground(Color.BLACK);
        }
        
        //LOCATION LABEL CONFIGURATION
        currentLocation.setText(InsideApp.userLocation);
        currentLocation.setFont(new Font("Verdana",Font.BOLD,17));
        currentLocation.setVisible(true);
        currentLocation.setHorizontalAlignment(JLabel.CENTER);
        currentLocation.setBounds(0, 30, 360, 30);
        if (darkMode) {
            currentLocation.setForeground(Color.WHITE);
        }
        else {
            currentLocation.setForeground(Color.BLACK);
        }
    
        //ADDING TO PANEL 
        add(Title);
        add(currentLocation);
        add(Chart);
    }

    public void updateLocation() { //THIS METHOD WAS CREATED BASED OFF A REFERENCE PROVIDED BY CHATGPT
        currentLocation.setText(InsideApp.userLocation);
        
    }

}