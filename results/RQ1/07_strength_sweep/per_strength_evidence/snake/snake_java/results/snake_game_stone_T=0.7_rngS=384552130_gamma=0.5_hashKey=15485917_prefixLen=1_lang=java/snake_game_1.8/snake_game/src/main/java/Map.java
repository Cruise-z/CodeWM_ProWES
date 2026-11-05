/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;

    /**
     * Constructor initializes the map with default values.
     */
    public Map() {
        // Map is initialized with default dimensions
    }

    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check for collision
     * @return true if collision with boundaries detected, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        // Check if position is outside the map boundaries
        return position.x < 0 || position.x >= WIDTH || 
               position.y < 0 || position.y >= HEIGHT;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return HEIGHT;
    }
}