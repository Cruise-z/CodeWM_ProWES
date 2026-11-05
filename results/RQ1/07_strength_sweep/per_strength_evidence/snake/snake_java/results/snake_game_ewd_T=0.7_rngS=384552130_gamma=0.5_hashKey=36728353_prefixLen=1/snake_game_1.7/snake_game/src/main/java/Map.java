/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles map dimensions and collision detection logic.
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
     * Constructor initializes the map with default dimensions
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions
     * 
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is valid (within map boundaries)
     * 
     * @param position The position to check
     * @return true if the position is valid, false otherwise
     */
    public boolean isValidPosition(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position collides with map boundaries
     * 
     * @param position The position to check for collision
     * @return true if there is a collision with boundaries, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        if (position == null) {
            return true;
        }
        
        return !isValidPosition(position);
    }
    
    /**
     * Gets the width of the game map
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}