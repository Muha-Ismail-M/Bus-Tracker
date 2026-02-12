import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter; 
import java.io.IOException;
import java.util.Scanner;
import javax.swing.*;

/**
 * This class is made mostly or entirely by Ahmad Alshobaki
 * The purpose of this class is for if the user wants to log into an account they made in order to save any settings they may have
 * Currently this only saves small information however it can be adjusted to save more things such as bookmarks, reminders and more 
 */

public class SignUpPage {

    //Gathers settings information from Settings.java (default settings)
    static int fontSize = Settings.getPrivateFont();
    static boolean isDarkMode = Settings.getPrivateDark();

    static String givenUsername;
    static String givenEMail;
    static String givenPassword;
    
    //A bool which decides if a text box has any string
    static boolean dontButtonUsername = false;
    static boolean dontButtonEMail = false;
    static boolean dontButtonPassword = false;
    
    //Bools that dictate if the username, email, and password are legit
    static boolean allowedUsername = false;
    static boolean allowedEMail = false;
    static boolean allowedPassword = false;
    
    //Collects the gmail information
    static String mailChecker = "";
    static String mailNameChecker = "";
    static String censorText = "";
    
    //Collects contents of the file
    public static String data = "";

    //Checks if dark theme is on and declares it so, collects and sets fontSize to given one
    public static void setTheme(boolean isDarkModeArg, int fontSizeArg) {
        isDarkMode = isDarkModeArg;
        fontSize = fontSizeArg;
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
        Image scaledImage = userIcon.getImage().getScaledInstance(100, 70, Image.SCALE_SMOOTH);
        ImageIcon scaledIcon = new ImageIcon(scaledImage);
        JLabel signUpPageIcon = new JLabel();
        signUpPageIcon.setIcon(scaledIcon);
        signUpPageIcon.setBounds(110, 60, 100, 70);
        signUpPageIcon.setVisible(true);

        
        //Creates all buttons on the current screen
        JButton usernameButton = createButton("Enter username...", 80, 180, 150, 30, fontSize, colour, textColour);
        JButton eMailButton = createButton("Enter email...", 80, 240, 150, 30, fontSize, colour, textColour);
        JButton passwordButton = createButton("Enter password...", 80, 300, 150, 30, fontSize, colour, textColour);
        JButton signUpButton = createButton("Sign up", 80, 400, 150, 30, fontSize, colour, textColour);
        JButton goBackButton = createButton("Home", 20, 100, 80, 20, (fontSize / 2), colour, textColour);
        
        //Sets up the area for error messages
        JLabel errorMsg = new JLabel("");
        errorMsg.setBounds(80, 430, 200, 100);
        errorMsg.setFont(new Font("Arial", Font.PLAIN, 12));
        errorMsg.setBackground(colour); 
        errorMsg.setForeground(Color.red);
        errorMsg.setPreferredSize(new Dimension(200, 100)); //chatgpt
        errorMsg.setVisible(true);
        
        //Creates the panel (inner contents of the outer frame) and adds texts
        JPanel signInContents = new JPanel();
        signInContents.setLayout(null);
        signInContents.setSize(360, 640);
        signInContents.setBackground(colour);
        signInContents.add(usernameButton);
        signInContents.add(eMailButton);
        signInContents.add(passwordButton);
        signInContents.add(signUpButton);
        signInContents.add(signUpPageIcon);
        signInContents.add(goBackButton);
        signInContents.add(errorMsg);
        
        
        //Allows for the text box to be used, and when clicked off with no text it resets (for username).
        usernameButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTextField usernameInput = new JTextField();
                usernameInput.setBounds(80, 180, 150, 30);
                signInContents.add(usernameInput);
                usernameInput.setVisible(true);
                
                usernameButton.setVisible(false);
                signInContents.revalidate();
                signInContents.repaint();
                
                usernameInput.addFocusListener(new FocusListener() 
                {
                        @Override
                        public void focusGained(FocusEvent e) {
                        usernameButton.setVisible(false);
                        usernameInput.setVisible(true);
                        dontButtonUsername = true;
                            
                        if ((usernameInput.getText().equals("")) && dontButtonEMail == false) {
                            eMailButton.setVisible(true);
                        } else if ((usernameInput.getText().equals("")) && dontButtonPassword == false) {
                            passwordButton.setVisible(true);
                        } 
                    }
                    public void focusLost(FocusEvent e) {
                        if ((usernameInput.getText().equals(""))) {
                            usernameButton.setVisible(true);
                            usernameInput.setVisible(false);
                            dontButtonUsername = false;
                        } else {
                            givenUsername = usernameInput.getText();
                        } //This else statement was fixed by chatGPT
                    }
                });
    
            }
        });
        
          //Allows for the text box to be used, and when clicked off with no text it resets (for email).
        eMailButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTextField eMailInput = new JTextField();
                eMailInput.setBounds(80, 240, 150, 30);
                signInContents.add(eMailInput);
                eMailInput.setVisible(true);
                
                eMailButton.setVisible(false);
                signInContents.revalidate();
                signInContents.repaint();
                
                eMailInput.addFocusListener(new FocusListener() 
                {
                    @Override
                    public void focusGained(FocusEvent e) {
                        eMailButton.setVisible(false);
                        eMailInput.setVisible(true);
                        dontButtonEMail = true;
                        
                         if ((eMailInput.getText().equals("")) && dontButtonUsername == false) {
                            usernameButton.setVisible(true);
                        } else if ((eMailInput.getText().equals("")) && dontButtonPassword == false) {
                            passwordButton.setVisible(true);
                        }
                        
                    }
                    public void focusLost(FocusEvent e) {
                        if ((eMailInput.getText().equals(""))) {
                            eMailButton.setVisible(true);
                            eMailInput.setVisible(false);
                            dontButtonEMail = false;
                        } else {
                            givenEMail = eMailInput.getText();
                        } //This else statement was fixed by chatGPT
                    }
                });
    
            }
        });
        
        //Allows for the text box to be used, and when clicked off with no text it resets (for password).
        passwordButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                JTextField passwordInput = new JTextField();
                passwordInput.setBounds(80, 300, 150, 30);
                signInContents.add(passwordInput);
                passwordInput.setVisible(true);
                
                passwordButton.setVisible(false);
                signInContents.revalidate();
                signInContents.repaint();
                
                passwordInput.addFocusListener(new FocusListener() 
                {
                    @Override
                    public void focusGained(FocusEvent e) {
                        passwordInput.setText(givenPassword);
                        passwordButton.setVisible(false);
                        passwordInput.setVisible(true);
                        dontButtonPassword = true;
                        
                         if ((givenPassword.equals("")) && dontButtonUsername == false) {
                            usernameButton.setVisible(true);
                        } else if ((givenPassword.equals("")) && dontButtonEMail == false) {
                            eMailButton.setVisible(true);
                        } else {
                            censorText = "";
                            for (int i = 0; i < givenPassword.length(); i++) {
                                censorText += "*";
                            }
                            passwordButton.setText(censorText);
                            signInContents.revalidate();
                            signInContents.repaint();
                        }
                    }
                    public void focusLost(FocusEvent e) {
                        givenPassword = passwordInput.getText();
                        if (givenPassword.length() != 0) {
                            censorText = "";
                            for (int i = 0; i < givenPassword.length(); i++) {
                                censorText += "*";
                            }
                            givenPassword = passwordInput.getText();
                            passwordButton.setText(censorText);
                            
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
        JFrame signInWindow = new JFrame();
        signInWindow.setVisible(true);
        signInWindow.setSize(360, 640);
        signInWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        signInWindow.add(signInContents);
        
        //Creates the button for collecting all the information and validating it (sign up).
        signUpButton.addActionListener(new ActionListener() 
        {
            @Override
            public void actionPerformed(ActionEvent e) {
                //Creates the file for saving profiles if it doesnt exist already
                try {
                  File myObj = new File("profileInfo.txt");
                  if (myObj.createNewFile()) {}
                } catch (IOException f) {
                  f.printStackTrace();
                }
    
                mailChecker = "";
                mailNameChecker = "";
                
                //checks if the username is legitmate
                char[] specialChars = {'!', '?', ',', '.', '/', ';', ':', '[', '{', '}', ']', '|', '\\', '<', '>', '@', '#', '$', '%', '^', '&', '*', '(', ')', '`', '~', '\'', '"', '-', '=', '+', ' '};
                if (givenUsername.length() < 21 && givenUsername.length() > 8) {
                    for (int i = 0; i < givenUsername.length(); i++) {
                        for (int j = 0; j < specialChars.length; j++) {
                            if (givenUsername.charAt(i) == specialChars[j]) {
                                allowedUsername = false;
                                break;
                            } else {
                                allowedUsername = true;
                            }
                        }
                    }
                } else {
                    allowedUsername = false;
                }
                
                //collects the name of the email and its company
                 for (int i = 0; i < givenEMail.length(); i++) {
                    if (givenEMail.charAt(i) == '@') {
                        for (int j = i; j < givenEMail.length(); j++) {
                            mailChecker += givenEMail.charAt(j);
                        }
                        break;
                    } else {
                        mailNameChecker += givenEMail.charAt(i);   
                    }
                }
                
                //checks if the email is from gmail or hotmail, and checks if the mail is legitmate
                if ((mailChecker).equals("@gmail.com") || (mailChecker).equals("@hotmail.com")) {
                    for (int i = 0; i < mailNameChecker.length(); i++) {
                        for (int j = 0; j < specialChars.length; j++) {
                            if (mailNameChecker.charAt(i) == specialChars[j]) {
                                allowedEMail = false;
                                break;
                            } else {
                                allowedEMail = true;
                            }
                        }
                    }
                }
                
                //checks if the password is valid
                if (givenPassword.length() < 21 && givenPassword.length() > 8) {
                    for (int i = 0; i < givenPassword.length(); i++) {
                        for (int j = 0; j < specialChars.length; j++) {
                            if (givenPassword.charAt(i) == specialChars[j] ) {
                                    for (int k = 0; k < givenPassword.length(); k++) {
                                    if (givenPassword.charAt(k) == Character.toUpperCase(givenPassword.charAt(k)) && Character.isLetter(givenPassword.charAt(k))) {
                                        allowedPassword = true;
                                        break;
                                    } else {
                                        allowedPassword = false;
                                    }
                                }
                            } 
                        }
                    }
                } else {
                    allowedPassword = false;
                }
                
                //Reads the file that contains saved profiles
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
                
                //Checks if a username or email tat is saved is matched with the given one
                String signedUsername = ":U:" + givenUsername;
                String signedEMail = ":E:" + givenEMail;
                String[] lines = data.split("\n"); 
                //Lines 348 and 349 were made by chatgpt, this chunk of code detects if a user with the same email or name already exists and sends an error message if so, otherwise it makes a profile
                for (String line : lines) {
                    if (line.contains(signedUsername) || line.contains(signedEMail)) {
                        errorMsg.setText("<html>Username or email already in use.");
                    } else {
                        if (allowedUsername == true && allowedEMail == true && allowedPassword == true) {
                            try {
                              FileWriter myWriter = new FileWriter("profileInfo.txt", true);
                              myWriter.write(":U:" + givenUsername + ":E:" + givenEMail + ":P:" + givenPassword + "*");
                              String darkModeCollecter;
                              if (isDarkMode == true) {
                                darkModeCollecter = ":D:T:D:";
                              } else {
                                darkModeCollecter = ":D:F:D:";
                              }
                              String fontSizeCollecter = (">" + String.valueOf(fontSize) + "<*");
                              myWriter.write(darkModeCollecter + fontSizeCollecter);
                              myWriter.write("\n");
                              myWriter.close();
                            } catch (IOException f) {
                              f.printStackTrace();
                            }         
                            LoginPage.main(args);
                            signInWindow.dispose();
                        } else if (allowedUsername == false) {
                            errorMsg.setText("<html>Invalid username, must be between 8 to 12 characters and contain no special characters.");
                        } else if (allowedEMail == false) {
                            errorMsg.setText("<html>Invalid email, must be a legitmate email.");
                        } else if (allowedPassword == false) {
                            errorMsg.setText("<html>Invalid password, must be between 8 to 12 characters and contain special characters.");
                        } 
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
                signInWindow.dispose();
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
}