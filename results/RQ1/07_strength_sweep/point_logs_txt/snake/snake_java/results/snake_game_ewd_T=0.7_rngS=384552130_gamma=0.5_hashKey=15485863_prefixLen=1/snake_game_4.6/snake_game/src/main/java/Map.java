/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 20;
    
    /**
     * Checks if the snake collides with the map boundaries or itself.
     * 
     * @param snake the snake object to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        int[] head = snake.getHead();
        
        // Check boundary collision
        if (head[0] < 0 || head[0] >= MAP_WIDTH || head[1] < 0 || head[1] >= MAP_HEIGHT) {
            return true;
        }
        
        // Check self collision
        int[][] body = snake.getBody();
        for (int i = 0; i < body.length; i++) {
            if (head[0] == body[i][0] && head[1] == body[i][1]) {
                return true;
            }
        }
        
        return false;
    }
}