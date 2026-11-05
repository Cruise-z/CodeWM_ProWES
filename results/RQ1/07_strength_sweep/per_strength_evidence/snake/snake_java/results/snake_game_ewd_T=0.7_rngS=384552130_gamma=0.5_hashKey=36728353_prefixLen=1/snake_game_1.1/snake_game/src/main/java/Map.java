/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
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
     * Checks if a given point collides with the map boundaries or snake body.
     * 
     * @param point The point to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(java.awt.Point point) {
        // Check boundary collision
        if (point.x < 0 || point.x >= this.width || point.y < 0 || point.y >= this.height) {
            return true;
        }
        
        // In a full implementation, we would also check for collision with snake body
        // For now, we only check boundaries
        return false;
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return this.height;
    }
}