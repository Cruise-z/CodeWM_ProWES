/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the map dimensions.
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
     * Checks if a given position collides with the map boundaries or the snake.
     *
     * @param snake The snake entity to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        java.awt.Point head = snake.getHead();
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision (snake collides with its own body)
        java.util.List<java.awt.Point> parts = snake.getParts();
        for (int i = 1; i < parts.size(); i++) {  // Start from index 1 to skip head
            if (head.equals(parts.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position) {
        // This method would typically be called from Food.generate()
        // For now, we'll leave it as a placeholder since the actual implementation
        // depends on how the snake's parts are accessed from the Food class
        // In a real implementation, we'd need access to the snake's parts
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}