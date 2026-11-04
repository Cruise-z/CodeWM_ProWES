/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries and collision detection logic.
 */
public class Map {
    /** Width of the game map */
    private static final int MAP_WIDTH = 20;
    
    /** Height of the game map */
    private static final int MAP_HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        Snake.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= MAP_WIDTH || head.y < 0 || head.y >= MAP_HEIGHT) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return MAP_WIDTH;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return MAP_HEIGHT;
    }
}