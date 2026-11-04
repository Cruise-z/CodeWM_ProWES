/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection with map boundaries.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;
    
    /**
     * Constructor for the Map class.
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
     * @return true if collision detected with map boundaries, false otherwise
     */
    public boolean checkCollision(Position position) {
        // Check if position is outside the map boundaries
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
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