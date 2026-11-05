/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;

    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }

    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if a given position collides with the map boundaries or obstacles.
     * A collision occurs when the position is outside the map boundaries.
     *
     * @param position The position to check for collision
     * @return true if there is a collision, false otherwise
     */
    public boolean checkCollision(Snake.Position position) {
        // Check if position is outside map boundaries
        if (position.x < 0 || position.x >= width || 
            position.y < 0 || position.y >= height) {
            return true;
        }
        
        // In a more complex implementation, we might check for obstacles here
        // For now, we only check boundaries
        
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}