/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection for the snake within the game environment.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** Default constructor for the Map class */
    public Map() {
        // Initialize map with default dimensions
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake entity to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHeadPosition();
        
        // Check boundary collisions
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision (excluding the head)
        for (int i = 0; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
                return true;
            }
        }
        
        // No collision detected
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