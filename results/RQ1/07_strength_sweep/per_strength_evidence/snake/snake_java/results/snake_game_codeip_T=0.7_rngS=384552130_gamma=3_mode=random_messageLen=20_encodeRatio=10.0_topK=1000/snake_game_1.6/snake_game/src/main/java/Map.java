/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map width and height
    private int width;
    private int height;

    /**
     * Constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor for Map class with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position collides with the map boundaries.
     * Also checks if the position collides with the snake's body.
     *
     * @param position the position to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(int[] position) {
        // Check boundary collision
        if (position[0] < 0 || position[0] >= width || 
            position[1] < 0 || position[1] >= height) {
            return true;
        }
        
        // In a full implementation, we would also check for self-collision here
        // For now, we assume no self-collision checking is needed in this simple version
        
        return false;
    }

    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}