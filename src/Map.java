import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage; 
import java.io.File;
import java.io.IOException; // (Provided by ChatGPT)
import java.util.ArrayList;
import java.util.List; 
import javax.imageio.ImageIO; // (Provided by ChatGPT)
import javax.swing.*;

/*    
 * Author: Ismail Munawar
 * Enhanced and Refined by ChatGPT
 * This code defines a Map class extending JPanel to display a map image with interactive functionality.
 * Users can zoom in and out using the mouse wheel, and drag the map around within the panel.
 * The map image can be loaded from a file, and the map is dynamically scaled and panned based on user interactions.
 * The code includes mouse listeners for zooming (with mouse wheel) and dragging (with mouse press and drag).
*/


/**
* Constructor to initialize the map panel with a given image path.
* It sets up the zoom level, initializes bus labels, and adds mouse listeners
* for zooming and dragging functionality and bus stop coordinates 
* @param imagePath The path to the image file to be displayed as the map.
* Credits: Ismail Munawar
*/  
public class Map extends JPanel { 
    private BufferedImage mapImage; 
    private double zoomLevel = 1.0; 
    private int offsetX = 0, offsetY = 0; 
    private Point lastDragPoint = null;
    private List<JLabel> busLabels;


    // Credits: Ismail Munawar 
    public Map(String imagePath) {
        busLabels = new ArrayList<>(); 

        try {
            mapImage = ImageIO.read(new File(imagePath));
        } catch (IOException ioException) {

            return;
        }
        

        /**
         * Updates the positions of all bus labels based on the current zoom level 
         * and offset values. This method recalculates the screen coordinates of each bus 
         * and updates their position within the map view.
         * Credits: Ismail/ChatGPT
         */
        addMouseWheelListener(new MouseAdapter() {
            @Override
            public void mouseWheelMoved(MouseWheelEvent mouseWheelEvent) {
                double zoomFactor = mouseWheelEvent.getPreciseWheelRotation() < 0 ? 1.1 : 0.9; 
                int mouseX = mouseWheelEvent.getX();
                int mouseY = mouseWheelEvent.getY();

                offsetX = (int) ((mouseX - offsetX) * (1 - zoomFactor) + offsetX); // (Provided by ChatGPT)
                offsetY = (int) ((mouseY - offsetY) * (1 - zoomFactor) + offsetY); // (Provided by ChatGPT)
                zoomLevel *= zoomFactor;

                // Update positions of all bus stops
                updateBusPositions();

                repaint();
            }
        });

        // Mouse listener for drag initiation
        // Credits: Ismail
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent mousePressEvent) {
                if (mousePressEvent.getButton() == MouseEvent.BUTTON1) {
                    lastDragPoint = mousePressEvent.getPoint();
                }
            }

            // Credits: Ismail Munawar (Refined by ChatGpt)
            @Override
            public void mouseReleased(MouseEvent mouseReleaseEvent) {
                if (mouseReleaseEvent.getButton() == MouseEvent.BUTTON1) {
                    lastDragPoint = null; 
                }
            }
        });

        // Mouse motion listener for dragging functionality
        // Credits: All mouse properties were provided by ChatGPT
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent mouseDragEvent) {
                if (lastDragPoint != null) {
                    int deltaX = mouseDragEvent.getX() - lastDragPoint.x;
                    int deltaY = mouseDragEvent.getY() - lastDragPoint.y;

                    offsetX += deltaX;
                    offsetY += deltaY;

                    int imageWidth = (int) (mapImage.getWidth() * zoomLevel);
                    int imageHeight = (int) (mapImage.getHeight() * zoomLevel);

                    int panelWidth = getWidth();
                    int panelHeight = getHeight();

                    //(Provided by ChatGPT)
                    if (offsetX > 0) offsetX = 0; // Don't let the map move off the left edge 
                    if (offsetY > 0) offsetY = 0; // Don't let the map move off the top edge 
                    if (offsetX < panelWidth - imageWidth) offsetX = panelWidth - imageWidth; // Don't let the map move off the right edge
                    if (offsetY < panelHeight - imageHeight) offsetY = panelHeight - imageHeight; // Don't let the map move off the bottom edge 

                    lastDragPoint = mouseDragEvent.getPoint();


                    updateBusPositions();

                    repaint();
                }
            }
        });

        // Add multiple bus stops
        // Credits: Ismail Munawar
        int[][] busStopCoordinates = {
            {150, 200}, {300, 150}, {450, 300}, {600, 400}, {750, 250},
            {200, 500}, {400, 550}, {800, 600}, {950, 350}, {1000, 450}
        };


    // Add bus stops using predefined coordinates
    // Credit: ismail
        for (int[] coordinates : busStopCoordinates) {
            addBusStop(coordinates[0], coordinates[1], "busIcon.png");
        }
    }

    /**
     * Updates the positions of all bus labels based on the current zoom level 
     * and offset values. This method recalculates the screen coordinates of each bus 
     * and updates their position within the map view.
     * Credits: Ismail Munawar (refined by ChatGPT)
     */
    private void updateBusPositions() {
        for (JLabel busLabel : busLabels) {
            String[] coordinates = busLabel.getName().split(","); // (Provided by ChatGpt)
            int busX = Integer.parseInt(coordinates[0]);
            int busY = Integer.parseInt(coordinates[1]);

            int screenX = (int) ((busX * zoomLevel) + offsetX); // (Provided by ChatGpt)
            int screenY = (int) ((busY * zoomLevel) + offsetY); // (Provided by ChatGpt)

            busLabel.setBounds(screenX, screenY, busLabel.getWidth(), busLabel.getHeight());
        }
    }

    /**
     * Adds a bus stop at the specified coordinates on the map with the provided icon.
     * The bus stop's coordinates are stored in the bus label's name attribute for 
     * later reference. The method also sets the position of the bus stop on the map.
     * 
     * @param mapX    The x-coordinate of the bus stop on the map.
     * @param mapY    The y-coordinate of the bus stop on the map.
     * @param iconPath The path to the bus stop's icon image.
     * Credits: Ismail Munawar (refined by ChatGPT)
     */
    private void addBusStop(int mapX, int mapY, String iconPath) {
        ImageIcon busIcon = new ImageIcon(iconPath);
        JLabel busLabel = new JLabel(busIcon);
        busLabel.setName(mapX + "," + mapY); // Store coordinates in the label's name Provided by ChatGpt
        busLabel.setBounds(0, 0, busIcon.getIconWidth(), busIcon.getIconHeight());
        add(busLabel);
        busLabels.add(busLabel);

        updateBusPosition(busLabel, mapX, mapY);

    }

    /**
     * Updates the position of a specific bus stop based on the given coordinates 
     * and the current zoom level and offset. The method recalculates the screen 
     * position and updates the bounds of the bus label on the map.
     * 
     * @param busLabel The label representing the bus stop.
     * @param busX     The x-coordinate of the bus stop on the map.
     * @param busY     The y-coordinate of the bus stop on the map.
     * Credits: Ismail Munawar (refined by ChatGPT)
     */
    private void updateBusPosition(JLabel busLabel, int busX, int busY) {
        int screenX = (int) ((busX * zoomLevel) + offsetX); // (Provided by ChatGPT)
        int screenY = (int) ((busY * zoomLevel) + offsetY); // (Provided by ChatGPT)
        busLabel.setBounds(screenX, screenY, busLabel.getWidth(), busLabel.getHeight());
    }

    
    // Paint method to draw the map image onto the panel
    // Credit: Ismail Munawar
    @Override
    protected void paintComponent(Graphics graphicsContext) {
        super.paintComponent(graphicsContext);

    // Draw the map image if it's available
    // Credit: Ismail Munawar
    if (mapImage != null) {
        int width = (int) (mapImage.getWidth() * zoomLevel);
        int height = (int) (mapImage.getHeight() * zoomLevel);
        graphicsContext.drawImage(mapImage, offsetX, offsetY, width, height, this);
    }

    // Draw lines connecting the bus stops
    // Credit: Credit Ismail Munawar
    if (busLabels.size() > 1) {
        for (int i = 0; i < busLabels.size() - 1; i++) {
            JLabel busLabel1 = busLabels.get(i);
            JLabel busLabel2 = busLabels.get(i + 1);

            String[] coordinates1 = busLabel1.getName().split(",");
            String[] coordinates2 = busLabel2.getName().split(",");
            int busX1 = Integer.parseInt(coordinates1[0]);
            int busY1 = Integer.parseInt(coordinates1[1]);
            int busX2 = Integer.parseInt(coordinates2[0]);
            int busY2 = Integer.parseInt(coordinates2[1]);

            int screenX1 = (int) ((busX1 * zoomLevel) + offsetX);
            int screenY1 = (int) ((busY1 * zoomLevel) + offsetY);
            int screenX2 = (int) ((busX2 * zoomLevel) + offsetX);
            int screenY2 = (int) ((busY2 * zoomLevel) + offsetY);

            graphicsContext.setColor(Color.RED);
            graphicsContext.drawLine(screenX1 + busLabel1.getWidth() / 2, screenY1 + busLabel1.getHeight() / 2,
                    screenX2 + busLabel2.getWidth() / 2, screenY2 + busLabel2.getHeight() / 2);
                    
        }
    }
    
}
    //Credits to Ahmad 
    public static boolean routeVisible = false;
    public static void gatherRouteVisible(boolean isRouteVisibleArg) {
        routeVisible = isRouteVisibleArg;
    }

    // Method to check if the route is visible
    // Credit: Ismail
    public boolean isRouteVisible() {
        return routeVisible;
    }


}


