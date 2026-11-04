/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles map dimensions and collision detection with boundaries.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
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
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     * 
     * @param position the position to check for collision
     * @return true if the position collides with boundaries, false otherwise
     */
    public boolean checkCollision(Snake.Position position) {
        // Check if position is outside the map boundaries
        return position.x < 0 || position.x >= width || 
               position.y < 0 || position.y >= height;
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}