/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection for the snake within the game boundaries.
 */
public class Map {
    /** Width of the game map */
    private static final int WIDTH = 20;
    
    /** Height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Default constructor for the Map class.
     * Initializes the game map with default dimensions.
     */
    public Map() {
        // Map is initialized with default width and height
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     * 
     * @param position The position to check for collision
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean checkCollision(Snake.Position position) {
        // Check if position is outside the map boundaries
        return position.x < 0 || position.x >= WIDTH || position.y < 0 || position.y >= HEIGHT;
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return HEIGHT;
    }
}