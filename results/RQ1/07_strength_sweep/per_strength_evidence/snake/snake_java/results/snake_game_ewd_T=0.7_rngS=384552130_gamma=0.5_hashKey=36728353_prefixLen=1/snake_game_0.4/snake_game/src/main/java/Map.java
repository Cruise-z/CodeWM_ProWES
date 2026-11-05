/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundary checks and collision detection with walls and the snake's own body.
 */
public class Map {
    // Default map dimensions
    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 20;
    
    /**
     * Checks if the given snake position collides with the map boundaries or the snake's own body.
     * 
     * @param snake The snake whose position is being checked for collisions
     * @return true if a collision occurs (out of bounds or with self), false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collision
        if (headX < 0 || headX >= MAP_WIDTH || headY < 0 || headY >= MAP_HEIGHT) {
            return true;
        }
        
        // Check self-collision (skip the head when checking against body segments)
        int[][] body = snake.getBody();
        for (int i = 1; i < body.length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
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