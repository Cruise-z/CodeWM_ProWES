/**
 * Map class represents the game map.
 * It handles map boundaries and collision detection.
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
        this.width = 20;
        this.height = 20;
    }

    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check for collision
     * @return true if collision with boundaries, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        return position.x < 0 || position.x >= width || 
               position.y < 0 || position.y >= height;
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