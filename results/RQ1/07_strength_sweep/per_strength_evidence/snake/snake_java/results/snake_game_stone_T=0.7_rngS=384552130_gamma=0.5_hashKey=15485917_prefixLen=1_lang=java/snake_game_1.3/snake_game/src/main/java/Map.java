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
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
    }

    /**
     * Checks if a given position collides with the map boundaries or snake body.
     * Collision occurs if position is outside the map boundaries or if it overlaps with snake body.
     *
     * @param position the position to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Position position) {
        // Check boundary collision
        if (position.x < 0 || position.x >= width || position.y < 0 || position.y >= height) {
            return true;
        }
        
        // Note: In a full implementation, we would also check for collision with snake body
        // For now, we only check boundary collision as per basic requirements
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}