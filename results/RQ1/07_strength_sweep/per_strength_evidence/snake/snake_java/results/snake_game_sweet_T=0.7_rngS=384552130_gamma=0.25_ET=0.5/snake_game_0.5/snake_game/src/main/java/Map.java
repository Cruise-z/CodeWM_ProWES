/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or itself.
 */
public class Map {
    // Dimensions of the game map
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake collides with the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collision
        if (headX < 0 || headX >= WIDTH || headY < 0 || headY >= HEIGHT) {
            return true;
        }
        
        // Check self collision
        int[][] body = snake.getBody();
        for (int i = 0; i < body.length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
                // Skip checking the head against itself
                if (i == 0) {
                    continue;
                }
                return true;
            }
        }
        
        return false;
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