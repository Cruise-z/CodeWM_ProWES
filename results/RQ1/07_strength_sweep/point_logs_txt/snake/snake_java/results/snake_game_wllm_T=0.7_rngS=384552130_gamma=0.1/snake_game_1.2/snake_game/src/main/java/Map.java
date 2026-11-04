/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or itself.
 */
public class Map {
    // Default dimensions of the game map
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check collision with map boundaries
        if (headX < 0 || headX >= WIDTH || headY < 0 || headY >= HEIGHT) {
            return true;
        }
        
        // Check collision with snake's own body
        // We skip the head (index 0) since it's always at the position we're checking
        for (int i = 1; i < snake.getLength(); i++) {
            int[] segment = snake.getBodySegment(i);
            if (headX == segment[0] && headY == segment[1]) {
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