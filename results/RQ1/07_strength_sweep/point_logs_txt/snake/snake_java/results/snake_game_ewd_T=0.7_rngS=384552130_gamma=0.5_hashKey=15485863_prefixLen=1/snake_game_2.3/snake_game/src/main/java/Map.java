/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or the snake itself.
 */
public class Map {
    // Width of the game map
    private static final int WIDTH = 20;
    
    // Height of the game map
    private static final int HEIGHT = 20;
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake object to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        Position head = snake.getHead();
        
        // Check collision with map boundaries
        if (head.getX() < 0 || head.getX() >= WIDTH || head.getY() < 0 || head.getY() >= HEIGHT) {
            return true;
        }
        
        // Check collision with self
        return snake.collidesWithSelf();
    }
}