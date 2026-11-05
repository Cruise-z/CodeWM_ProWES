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
     * Checks if a given position collides with the map boundaries or snake body.
     * 
     * @param position The position to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        // Check boundary collision
        if (position.x < 0 || position.x >= this.width || 
            position.y < 0 || position.y >= this.height) {
            return true;
        }
        
        // For now, we only check boundary collisions
        // In a full implementation, we would also check against snake body positions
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