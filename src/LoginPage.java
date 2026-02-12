import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import javax.swing.*;
import java.io.FileWriter; 
import java.io.IOException;

/**
 * This class is made mostly or entirely by Ahmad Alshobaki
 * The purpose of this class is for if the user wants to log into an account they made in order to save any settings they may have
 * Currently this only saves small information however it can be adjusted to save more things such as bookmarks, reminders and more 
 */
//Imports necessary libraries

public class LoginPage
{
    
    //Gathers settings information from Settings.java (default settings)
    static int fontSize = Settings.getPrivateFont();
    static boolean isDarkMode = Settings.getPrivateDark();
    
    //Saves the profile information given by the user
    static String givenUsername;
    static String givenEMail;
    static String givenPassword;
    
    //Bools which decides if a text box has any string inside
    static boolean dontButtonUsername = false;
    static boolean dontButtonEMail = false;
    static boolean dontButtonPassword = false;
    
    //Creates the string which will add the censor above the password
    static String censorText = "";
    
    //Collects contents of the file
    public static String data = "";
    
    //Boolean which decides if the user is currently logged in
    public static boolean isLoggedIn;

    /**
     * Sets the theme of the interface by changing theme settings to given theme settings
     * Is used to update the theme whenever a change occours
     */
    public static void setTheme(boolean isDarkModeArg, int fontSizeArg) {
        isDarkMode = isDarkModeArg;
        fontSize = fontSizeArg;
    }
    
    /**
     * Saves the current settings of the user if they are logged in to their account.
     * If the user changes something in settings and presses "save", that button will activate this
     * to remove the old settings and apply the new ones in profileInfo.txt
     */
    public static void saveSettings(boolean loggedIn) {
        //This chunk of code deletes the previous settings of the user if they are logged in and click save
        if (loggedIn) {
            //Lines 59 to 74 are modified by chatGPT

            //Takes the information from profileInfo.txt (data) and puts it into an editable string
                        StringBuilder modifiedData = new StringBuilder(data);             
                        int i = 0;
                        while (i < modifiedData.length()) {

                            //Removes everything inbetween the asteriks including the asteriks themselves
                            if (modifiedData.charAt(i) == '*') {
                                int end = modifiedData.indexOf("*", i + 1);
                                if (end != -1) {
                                    modifiedData.delete(i, end + 1);
                                } else {
                                    modifiedData.deleteCharAt(i);
                                }
                            } else {
                                i++;
                            } 
                }

                //This chunk of code inputs the new settings

                //Checks if dark mode is true and inputs in new dark mode settings
                String darkModeCollecter;
                      if (isDarkMode == true) {
                        //Identifier for dark mode themes
                        darkModeCollecter = ":D:T:D:";
                      } else {
                        darkModeCollecter = ":D:F:D:";
                      }
                      
                      //Collects the font size and puts it in the identifiers "><"
                      String fontSizeCollecter = (">" + String.valueOf(fontSize) + "<");
                      //Adds the new settings into the data string
                      modifiedData.append("*").append(darkModeCollecter).append(fontSizeCollecter).append("*\n");
                      data = modifiedData.toString();
                    try {
                            try ( //Writes the new data into profileInfo.txt
                                    FileWriter myWriter = new FileWriter("profileInfo.txt")) {
                                myWriter.write(data);
                            }
                    } catch (IOException f) {
                    }  
        }
    }
    public static void main(String[] args) {
        //Default colours (theme)
        Color textColour = Color.black;
        Color colour = Color.white;

        //Changes theme if dark mode is on
        if (isDarkMode) {
            textColour = Color.white;
            colour = Color.black;
        } 

        //Makes the icon for the page
        ImageIcon userIcon = new ImageIcon("user-icon.png");

        // Made bychatGPT, adjusts the dimensions of the image (lines 117 to 120)
        Image scaledImage = userIcon.getImage().getScaledInstance(100, 70, Image.SCALE_SMOOTH); 
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel logInPageIcon = new JLabel();
        logInPageIcon.setIcon(scaledIcon);
        logInPageIcon.setBounds(110, 60, 100, 70);
        logInPageIcon.setVisible(true);
        
        //Makes all buttons on the current screen
        //Includes the variable name, the text on the button, the location, the size of the font, and the colours (depending on settings)
        JButton usernameButton = createButton("Enter username...", 80, 180, 150, 30, fontSize, colour, textColour);
        JButton eMailButton = createButton("Enter email...", 80, 240, 150, 30, fontSize, colour, textColour);
        JButton passwordButton = createButton("Enter password...", 80, 300, 150, 30, fontSize, colour, textColour);
        JButton logInButton = createButton("Log in", 80, 400, 150, 30, fontSize, colour, textColour);
        JButton goBackButton = createButton("Home", 20, 100, 80, 20, (fontSize / 2), colour, textColour);
        JButton noAccountButton = createButton("Sign up", 100, 500, 100, 30, (fontSize / 2), colour, Color.blue);
        JButton logOutButton = createButton("Log out", 100, 550, 100, 30, (fontSize / 2), colour, textColour);
        
        //Sets up the area for error messages
        JLabel errorMsg = new JLabel("");
        errorMsg.setBounds(80, 430, 200, 100);
        errorMsg.setFont(new Font("Arial", Font.PLAIN, 12));
        errorMsg.setBackground(colour); 
        errorMsg.setForeground(Color.red);
        errorMsg.setPreferredSize(new Dimension(200, 100)); //Made by chatGPT
        errorMsg.setVisible(true);
        
        //Makes the panel (inner contents of the outer frame) and adds the buttons to it
        JPanel signInContents = new JPanel();
        signInContents.setLayout(null);
        signInContents.setSize(360, 640);
        signInContents.setBackground(colour);
        signInContents.add(usernameButton);
        signInContents.add(eMailButton);
        signInContents.add(passwordButton);
        signInContents.add(logInButton);
        signInContents.add(logInPageIcon);
        signInContents.add(goBackButton);
        signInContents.add(errorMsg);
        signInContents.add(noAccountButton);
        signInContents.add(logOutButton);
        
        //Adds a listener to the button, meaning any action done to the button is detected
        //This button is for taking in the given username of the user
        usernameButton.addActionListener(new ActionListener() 
        {
            //@Override overrides the current class and method to create an inner class and method to preform certain commands
            @Override

            //Detects if the button is pressed, when pressed creates a text input for the user and makes the button invisible (to make way for the text)
            public void actionPerformed(ActionEvent e) {
                JTextField usernameInput = new JTextField();
                usernameInput.setBounds(80, 180, 150, 30);
                signInContents.add(usernameInput);
                usernameInput.setVisible(true);
                
                usernameButton.setVisible(false);
                //Refreshes the panel for changes
                signInContents.revalidate();
                signInContents.repaint();
                
                //Listens to any activity done to the input box
                usernameInput.addFocusListener(new FocusListener() 
                {
                        //See line 163
                        @Override

                        //If the user is on the text box, keep it visible
                        public void focusGained(FocusEvent e) {
                        usernameButton.setVisible(false);
                        usernameInput.setVisible(true);

                        //dontButtonUsername tells the other buttons to not close the text box if they are pressed
                        dontButtonUsername = true;
                            
                        //If the other buttons are empty, close them when this button is interacted with
                        if (dontButtonEMail == false) {
                            eMailButton.setVisible(true);
                        } 
                        if (dontButtonPassword == false) {
                            passwordButton.setVisible(true);
                        } 
                    }

                    //If the user exits the text box and there is no text, close the text box
                    public void focusLost(FocusEvent e) {
                        if ((usernameInput.getText().equals(""))) {
                            usernameButton.setVisible(true);
                            usernameInput.setVisible(false);
                            dontButtonUsername = false;
                            //This else statement was made by chatGPT
                        } else {
                            //If the text box isn't empty, take the infomation from it
                            givenUsername = usernameInput.getText();
                        }
                    }
                });
            }
        });
        
        //See line 159 & 160
        eMailButton.addActionListener(new ActionListener() 
        {
            //See line 163
            @Override

            //See line 166
            public void actionPerformed(ActionEvent e) {
                JTextField eMailInput = new JTextField();
                eMailInput.setBounds(80, 240, 150, 30);
                signInContents.add(eMailInput);
                eMailInput.setVisible(true);
                
                eMailButton.setVisible(false);
                signInContents.revalidate();
                signInContents.repaint();
                
                //See line 178
                eMailInput.addFocusListener(new FocusListener() 
                {
                    @Override
                    public void focusGained(FocusEvent e) {
                        eMailButton.setVisible(false);
                        eMailInput.setVisible(true);
                        dontButtonEMail = true;
                        
                         if (dontButtonUsername == false) {
                            usernameButton.setVisible(true);
                        }
                         if (dontButtonPassword == false) {
                            passwordButton.setVisible(true);
                        }
                    }

                    //See line 201
                    public void focusLost(FocusEvent e) {
                        if ((eMailInput.getText().equals(""))) {
                            eMailButton.setVisible(true);
                            eMailInput.setVisible(false);
                            dontButtonEMail = false;

                            //See line 206
                        } else {
                            givenEMail = eMailInput.getText();
                        } 
                    }
                });
            }
        });
        
        //See line 159 & 160
        passwordButton.addActionListener(new ActionListener() 
        {
            //See line 163
            @Override

            //See line 166
            public void actionPerformed(ActionEvent e) {
                JTextField passwordInput = new JTextField();
                passwordInput.setBounds(80, 300, 150, 30);
                signInContents.add(passwordInput);
                passwordInput.setVisible(true);
                
                passwordButton.setVisible(false);
                signInContents.revalidate();
                signInContents.repaint();
                
                //See line 178
                passwordInput.addFocusListener(new FocusListener() 
                {
                    @Override

                    public void focusGained(FocusEvent e) {
                        passwordInput.setText(givenPassword);
                        passwordButton.setVisible(false);
                        passwordInput.setVisible(true);
                        dontButtonPassword = true;

                         if (dontButtonUsername == false) {
                            usernameButton.setVisible(true);
                        }
                        if (dontButtonEMail == false) {
                            eMailButton.setVisible(true);
                        } 

                        //This block of code refreshes the text used to censor the password to be accurate in real time
                        censorText = "";
                        for (int i = 0; i < givenPassword.length(); i++) {
                            censorText += "*";
                        }
                        passwordButton.setText(censorText);
                        signInContents.revalidate();
                        signInContents.repaint();
                        
                    }

                    //If the user exits from the text box for password, gathers the information of password and refreshes the censor
                    public void focusLost(FocusEvent e) {
                        givenPassword = passwordInput.getText();
                        if (givenPassword.length() != 0) {
                            censorText = "";
                            for (int i = 0; i < givenPassword.length(); i++) {
                                censorText += "*";
                            }
                            givenPassword = passwordInput.getText();
                            passwordButton.setText(censorText);
                            //If there is no text, close the box with no censor
                        } else {
                            passwordButton.setText("Password");
                            dontButtonPassword = false;
                        }
                        passwordInput.setVisible(false);
                        passwordButton.setVisible(true);
                    }
                });
            }
        });
        
        //Creates the popup/frame of the program
        JFrame logInWindow = new JFrame();
        logInWindow.setVisible(true);
        logInWindow.setSize(360, 640);
        logInWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        logInWindow.add(signInContents);
        
        //Creates the button for collecting all the information and validating it by checking if the user exists already
        logInButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                //This block of code creates a new file (if there isnt one already) that saves all the profiles and their information
                //Also reads the file (if it exists) and puts it into a variable 
                try {
                  data = "";
                  File myObj = new File("profileInfo.txt");
                  Scanner reader = new Scanner(myObj);
                  while (reader.hasNextLine()) {
                    data += reader.nextLine();
                  }
                  reader.close();
                } catch (FileNotFoundException f) {
                  f.printStackTrace();
                }

                //Checks if a username or email that is saved is matched with the given one
                String signedUsername = ":U:" + givenUsername;
                String signedEMail = ":E:" + givenEMail;
                String signedPassword = ":P:" + givenPassword;
                //Lines 367 to 377 were modified by chatGPT, these lines check if the user matches up and reads the settings (to implement them)
                String[] lines = data.split("\n"); 
                for (String line : lines) {
                    if ((line.contains(signedUsername) || line.contains(signedEMail) || line.contains(signedPassword)) && isLoggedIn == false) {
                         String fontSizeCollecter = "";
                          isLoggedIn = true;
                        for (String line2 : lines) {
                        if (line2.contains(":D:T:D:")) {
                            isDarkMode = true;
                        } else if (line2.contains(":D:F:D")) {
                            isDarkMode = false;
                        }
                        
                        //Reads the font size
                        for (int i = 0; i < line.length(); i++) {
                            if (line2.charAt(i) == '>') {
                                i++;
                                while (line2.charAt(i) != '<') {
                                    fontSizeCollecter += line.charAt(i);
                                    i++;
                                }
                            }
                        }
                        fontSize = Integer.parseInt(fontSizeCollecter);
                    }
                    //Sets the theme of all pages based on the new given settings
                    Settings.setThemeAll(isDarkMode, fontSize);
                    String[] args = {""};
                    MainClass.main(args);
                    logInWindow.dispose();
                    
                } else {
                    errorMsg.setText("<html>Could not find user.");
                }
              }
            }
            });
        
        //Closes loginPage and opens home page
        goBackButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                MainClass.main(args);
                logInWindow.dispose();
            }
        });

        //Closes loginPage and opens signUpPage
        noAccountButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                SignUpPage.main(args);
                logInWindow.dispose();
            }
        });

        //Logs out of the user 
        logOutButton.addActionListener(new ActionListener()
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                isLoggedIn = false;
                isDarkMode = false;
                fontSize = 14;
                Settings.setThemeAll(isDarkMode, fontSize);
            }
        });
        
    }

    /* 
     * Method for creating buttons
     * add their text, location, size, font and colours
    */
    public static JButton createButton(String text, int x, int y, int width, int height, int fontSize, Color bgColour, Color textColour) {
            JButton button = new JButton(text);
            button.setFont(new Font("Arial", Font.PLAIN, fontSize));
            button.setBounds(x, y, width, height);
            button.setForeground(textColour);  
            button.setBackground(bgColour);
            return button;
    }

    //Sends out the information of if the user is currently logged in
    public static boolean getLoggedIn() {
            return isLoggedIn;
        }
}
