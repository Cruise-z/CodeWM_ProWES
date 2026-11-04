/**
 * Map class represents the game map defining boundaries and collision areas.
 * It handles collision detection for the snake within the game boundaries.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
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
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean checkCollision(Position position) {
        // Check if position is outside the map boundaries
        return position.getX() < 0 || 
               position.getX() >= width || 
               position.getY() < 0 || 
               position.getY() >= height;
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