import java.awt.*;
import javax.swing.*;

/*    
 * Author: Ismail Munawar
 * Enhanced and Refined by ChatGPT
 * This code creates a settings page for a Java Swing application where users can adjust the theme (dark or light mode), 
 * font size, and manage notifications, profile, and payment settings. 
 * It includes functionality to toggle the theme, save font size preferences, 
 * and open a payment settings window where users can enter and save payment details.
*/


/**
 * The Settings class is responsible for managing the global settings 
 * related to theme (dark or light mode), font size, and payment information. 
 * It provides methods to set the theme for all pages in the app and store 
 * payment-related information securely.
 * 
 * Credits: Ismail Munawar (Refined by ChhatGpt)
 */
public class Settings {

    private static boolean isDarkMode = false; // Tracks whether dark mode is enabled
    private static int fontSize = 14; // Default font size

    // Fields to store payment information
    // Credits: Ismail Munawar
    private static String cardNumber = "";
    private static String cardholderName = "";
    private static String expiryDate = "";
    private static String cvv = "";

    /**
     * Sets the theme and font size for the entire app.
     * This method propagates the dark mode and font size settings 
     * to various pages in the application, including LoginPage, 
     * SignUpPage, InsideApp, and Schedule.
     *
     * @param isDarkModeArg Boolean indicating whether dark mode is enabled.
     * @param fontSizeArg Integer specifying the desired font size for the app.
     * Credits: Ahmad
     */
    public static void setThemeAll(boolean isDarkModeArg, int fontSizeArg) {
        LoginPage.setTheme(isDarkModeArg, fontSizeArg);
        SignUpPage.setTheme(isDarkModeArg, fontSizeArg);
        InsideApp.setTheme(isDarkModeArg);
        Schedule.setTheme(isDarkMode);
        isDarkMode = isDarkModeArg;
        fontSize = fontSizeArg;
    }
    
    /**
     * Main method,
     * Launches the settings window for the application.
     * It allows users to toggle themes, set font sizes, manage notifications,
     * and navigate to other sections like Profile, Payment, or Home.
     * Updates the appearance and settings based on user actions.
     * Credits: Ismail Munawar
     */
    public static void main(String[] args) {
        JFrame frame = new JFrame("Settings"); // Main frame for settings window
        JPanel panel = new JPanel();
        panel.setLayout(null); // Using null layout for manual positioning of components
        panel.setBackground(new Color(240, 240, 255)); // Light background color for the panel

        // Title label for the Settings page
        JLabel titleLabel = createLabel("Settings", 50, 10, 260, 30, fontSize);
        
        // Appearance section header
        JLabel appearanceLabel = createLabel("Appearance", 20, 50, 200, 30, fontSize);
        
        // Button to toggle between light and dark theme
        JButton toggleThemeButton = createButton("Toggle Theme", 100, 80, 150, 30, fontSize);

        
        // Font size label and input field
        JLabel fontSizeLabel = createLabel("Font Size:", 50, 120, 80, 30, fontSize);
        JTextField fontSizeField = new JTextField(String.valueOf(fontSize));
        fontSizeField.setBounds(130, 120, 150, 30);
        panel.add(fontSizeField);

        // Action listener for font size change
        // Credits: Ismail/ChatGpt
        fontSizeField.addActionListener(e -> {
            String inputText = fontSizeField.getText().trim();

            if (inputText.matches("\\d+")) { // Ensure the input is a valid number
                int newSize = Integer.parseInt(inputText);

                if (newSize >= 8 && newSize <= 18) {
                    fontSize = newSize;
                    updateFontSize(panel, fontSize); // Update the font size across all components
                    panel.revalidate();  // Ensure the layout is updated
                    panel.repaint();     // Ensure the components are redrawn with the new font size
                } else {
                    JOptionPane.showMessageDialog(frame, "Font size must be between 8 and 18.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    fontSizeField.setText(String.valueOf(fontSize)); // Reset to the current valid font size
                }
            } else {
                JOptionPane.showMessageDialog(frame, "Font size must be a number.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                fontSizeField.setText(String.valueOf(fontSize)); // Reset to the current valid font size
            }
        });


        // Notifications section header
        // Credits: Ismail Munawar
        JLabel notificationsLabel = createLabel("Notifications", 20, 160, 200, 30, fontSize);
        JCheckBox notificationsCheckbox = new JCheckBox("Enable Notifications");
        notificationsCheckbox.setBounds(100, 190, 200, 30);
        notificationsCheckbox.setSelected(true); // Default value for notifications

        // Buttons for Save, Profile, Payment settings and Home button
        // Credits: Ismail Munwar
        JButton saveButton = createButton("Save Settings", 100, 280, 150, 30, fontSize);
        JButton profileButton = createButton("Profile", 100, 320, 150, 30, fontSize);
        JButton paymentButton = createButton("Payment", 100, 360, 150, 30, fontSize);
        JButton goBackButton = createButton("Home", 135, 400, 80, 20, fontSize / 2);


        //Code to initialise going back button
        JPanel backButtonPanel = new JPanel();
        backButtonPanel.add(goBackButton);


        // Adding components to the panel
        // Credits: Ismail Munawar
        panel.add(titleLabel);
        panel.add(appearanceLabel);
        panel.add(toggleThemeButton);
        panel.add(fontSizeLabel);
        panel.add(notificationsLabel);
        panel.add(notificationsCheckbox);
        panel.add(saveButton);
        panel.add(goBackButton);
        panel.add(profileButton);
        panel.add(paymentButton);

        // Toggle the theme when the "Toggle Theme" button is clicked
        //Credits: Ismail Munawar
        toggleThemeButton.addActionListener(e -> {
            isDarkMode = !isDarkMode; // Toggle between dark and light mode
            updateTheme(panel, titleLabel, appearanceLabel, fontSizeLabel, notificationsLabel, saveButton, toggleThemeButton, profileButton, paymentButton);
        });

        // Open the payment window when the "Payment" button is clicked
        // Credits: Ismail Munawar
        paymentButton.addActionListener(e -> openPaymentWindow());

        //Credits for profileButton and saveButton are to Ahmad.
        profileButton.addActionListener(e -> {
        LoginPage.main(args);
        frame.dispose();
        });

        //Credits to Ismail for goBackButton
        goBackButton.addActionListener(e -> {
        MainClass.main(args);
        frame.dispose();
        });

        //Credits to Ahmaed for dark mode
        saveButton.addActionListener(e -> {
        setThemeAll(isDarkMode, fontSize);
        boolean isLoggedIn = LoginPage.getLoggedIn();
        LoginPage.saveSettings(isLoggedIn);
        updateTheme(panel, titleLabel, appearanceLabel, fontSizeLabel, notificationsLabel, saveButton, toggleThemeButton, profileButton, paymentButton);
        updateFontSize(panel, fontSize);
        });

        // Update theme and font size at the start
        // Credits: Ismail Munawar
        updateTheme(panel, titleLabel, appearanceLabel, fontSizeLabel, notificationsLabel, saveButton, toggleThemeButton, profileButton, paymentButton);
        updateFontSize(panel, fontSize);

        // Final setup of the main frame
        // Credits: Ismail Munawar
        frame.add(panel);
        frame.setSize(360, 640); 
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 
        frame.setVisible(true); 
    }

    /**
     * Creates a JLabel with specified text, position, size, and font.
     * @param text     The text to display on the label.
     * @param x        The x-coordinate of the label.
     * @param y        The y-coordinate of the label.
     * @param width    The width of the label.
     * @param height   The height of the label.
     * @param fontSize The font size of the label text.
     * @return A JLabel configured with the specified properties.
     * Credits: Ismail Munawar
     */
    public static JLabel createLabel(String text, int x, int y, int width, int height, int fontSize) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.PLAIN, fontSize));
        label.setBounds(x, y, width, height);
        return label;
    }

    /**
     * Creates a JButton with specified text, position, size, and font.
     * @param text     The text to display on the button.
     * @param x        The x-coordinate of the button.
     * @param y        The y-coordinate of the button.
     * @param width    The width of the button.
     * @param height   The height of the button.
     * @param fontSize The font size of the button text.
     * @return A JButton configured with the specified properties.
     * Credits: Ismail Munawar
     */
    public static JButton createButton(String text, int x, int y, int width, int height, int fontSize) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.PLAIN, fontSize));
        button.setBounds(x, y, width, height);
        return button; 
    }

    /**
     * Updates the theme of the provided components to match the current mode (dark or light).
     * @param panel      The main panel where theme changes will be applied.
     * @param components The components whose theme will be updated.
     * Credits: Ismail (Refined by ChatGpt)
     */
    public static void updateTheme(JPanel panel, JComponent... components) { // (Provided by ChatGpt)
        boolean dark = isDarkMode;
        Color background = dark ? Color.BLACK : Color.WHITE; // (Provided by ChatGpt)
        Color foreground = dark ? Color.WHITE : Color.BLACK; // (Provided by ChatGpt)
        Color buttonBackground = dark ? Color.DARK_GRAY : Color.LIGHT_GRAY;

        //Credits: Ismail Munawar
        panel.setBackground(background);
        for (JComponent component : components) {
            if (component instanceof JButton) {
                component.setBackground(buttonBackground);
                component.setForeground(foreground);
                component.setBorder(BorderFactory.createLineBorder(foreground, 2));
            } else if (component instanceof JLabel) {
                component.setForeground(foreground);
            }
        }
    }

    /**
     * Updates the font size of all components within a container.
     * @param container The container whose components' font sizes will be updated.
     * @param size      The new font size to apply.
     * Credits: Ismail Munawar
     */
    public static void updateFontSize(Container container, int size) {
        Font newFont = new Font("Arial", Font.PLAIN, size);
        for (Component component : container.getComponents()) { // (Provided by ChatGpt)
            component.setFont(newFont);
            if (component instanceof Container nestedContainer) { // (Provided by ChatGpt)
                updateFontSize(nestedContainer, size); // Recursively update font size for nested containers (Provided by ChatGpt)
            }
        }
    }

    
    /**
    * Opens the payment settings window for managing card details.
    * Provides fields to enter and save card number, cardholder name, expiry date, and CVV.
    * Credits: Ismail Munawar
    */
    public static void openPaymentWindow() {
        JFrame paymentFrame = new JFrame("Payment Settings");
        JPanel paymentPanel = new JPanel();
        paymentPanel.setLayout(null);
        paymentPanel.setBackground(new Color(240, 240, 255));


        // Payment information fields (Card Number, Cardholder Name, Expiry Date, CVV)
        // Credits: Ismail Munawar
        JLabel cardLabel = createLabel("Card Number:", 50, 50, 100, 30, fontSize);
        JTextField cardField = new JTextField(cardNumber);
        cardField.setBounds(160, 50, 150, 30);

        JLabel nameLabel = createLabel("Cardholder Name:", 50, 100, 120, 30, fontSize);
        JTextField nameField = new JTextField(cardholderName);
        nameField.setBounds(160, 100, 150, 30);

        JLabel expiryLabel = createLabel("Expiry Date (MM/YY):", 50, 150, 150, 30, fontSize);
        JTextField expiryField = new JTextField(expiryDate);
        expiryField.setBounds(160, 150, 150, 30);

        JLabel cvvLabel = createLabel("CVV:", 50, 200, 100, 30, fontSize);
        JTextField cvvField = new JTextField(cvv);
        cvvField.setBounds(160, 200, 150, 30);

        JButton savePaymentButton = createButton("Save Payment Info", 100, 260, 200, 30, fontSize);

        // Action listener to handle payment info saving 
        // Credit: Ismail Munawar
        savePaymentButton.addActionListener(e -> {
            String cardNumInput = cardField.getText().trim();
            String nameInput = nameField.getText().trim();
            String expiryInput = expiryField.getText().trim();
            String cvvInput = cvvField.getText().trim();

            // Validation for card details (Provided by ChatGpt)
            if (!cardNumInput.matches("\\d{16}") || nameInput.isEmpty() || expiryInput.isEmpty() || cvvInput.isEmpty()) {
                JOptionPane.showMessageDialog(paymentFrame, "Please fill all fields correctly.", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (!expiryInput.matches("(0[1-9]|1[0-2])/(\\d{2})")) { 
                JOptionPane.showMessageDialog(paymentFrame, "Invalid expiry format. Use MM/YY.", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Save the payment details
            cardNumber = cardNumInput;
            cardholderName = nameInput;
            expiryDate = expiryInput;
            cvv = cvvInput;

            JOptionPane.showMessageDialog(paymentFrame, "Payment information saved successfully!");
        });

        // Adding payment fields and save button to the panel
        // Credits: Ismail Munawar
        paymentPanel.add(cardLabel);
        paymentPanel.add(cardField);
        paymentPanel.add(nameLabel);
        paymentPanel.add(nameField);
        paymentPanel.add(expiryLabel);
        paymentPanel.add(expiryField);
        paymentPanel.add(cvvLabel);
        paymentPanel.add(cvvField);
        paymentPanel.add(savePaymentButton);
        paymentFrame.add(paymentPanel);
        paymentFrame.setSize(360, 360);
        paymentFrame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        paymentFrame.setVisible(true);
    }
    
    //Shares the settings to other classes (Ahmad)
    public static boolean getPrivateDark() {
            return isDarkMode;
        }
    public static int getPrivateFont() {
            return fontSize;
        }
}
