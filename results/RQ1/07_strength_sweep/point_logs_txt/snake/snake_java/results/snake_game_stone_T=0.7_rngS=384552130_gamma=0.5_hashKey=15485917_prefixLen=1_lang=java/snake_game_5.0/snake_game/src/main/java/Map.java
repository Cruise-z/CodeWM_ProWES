/**
 * Map class represents the game map.
 * It handles map boundaries, collision detection, and position validation.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;

    /**
     * Default constructor for Map.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }

    /**
     * Checks if a given position collides with map boundaries.
     *
     * @param position the position to check for collision
     * @return true if collision with boundaries, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        // Check if position is outside the map boundaries
        return position.x < 0 || position.x >= width || 
               position.y < 0 || position.y >= height;
    }

    /**
     * Checks if a given position is valid (not occupied by obstacles).
     * For this simple implementation, we assume no obstacles other than boundaries.
     *
     * @param position the position to validate
     * @return true if position is valid, false otherwise
     */
    public boolean isPositionValid(java.awt.Point position) {
        // In this basic implementation, we only check boundaries
        // Return true if position is within map bounds
        return !checkCollision(position);
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }
}