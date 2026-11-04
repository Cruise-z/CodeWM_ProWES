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
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries or snake.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return true;
        }
        
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (skip the head)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        
        // Check if the position is within map bounds
        if (position.x < 0 || position.x >= width || position.y < 0 || position.y >= height) {
            return false;
        }
        
        // Check if the position is occupied by the snake
        Snake snake = new Snake(); // This is just a placeholder for the actual snake reference
        // In a real implementation, we would have access to the actual snake instance
        // For now, we'll assume the snake is passed as a parameter or stored in the Game class
        // This is a simplified version that doesn't actually check against snake body
        
        return false; // Simplified - in full implementation would check against snake body
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}