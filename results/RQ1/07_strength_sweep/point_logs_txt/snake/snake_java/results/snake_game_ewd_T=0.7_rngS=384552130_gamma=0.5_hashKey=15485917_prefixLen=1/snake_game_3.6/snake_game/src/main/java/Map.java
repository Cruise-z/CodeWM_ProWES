/**
 * Map class represents the game map that defines boundaries and handles collision detection.
 * This class provides information about the map dimensions and checks for collisions.
 */
public class Map {
    /** The width of the game map in pixels */
    private int width;
    
    /** The height of the game map in pixels */
    private int height;
    
    /** The size of each grid cell in pixels */
    private static final int CELL_SIZE = 20;

    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Default map size (width and height in pixels)
        this.width = 600;
        this.height = 400;
    }

    /**
     * Checks if the given snake position collides with the map boundaries or the snake's own body.
     *
     * @param snake the snake object to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collisions
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision (skip the head when checking body segments)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width in pixels
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height in pixels
     */
    public int getHeight() {
        return height;
    }
}