/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake the snake object to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collisions
        if (headX < 0 || headX >= MAP_WIDTH || headY < 0 || headY >= MAP_HEIGHT) {
            return true;
        }
        
        // Check self-collision (head collides with any body segment)
        java.util.List<int[]> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) { // Start from index 1 to skip head
            int[] segment = body.get(i);
            if (headX == segment[0] && headY == segment[1]) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
}