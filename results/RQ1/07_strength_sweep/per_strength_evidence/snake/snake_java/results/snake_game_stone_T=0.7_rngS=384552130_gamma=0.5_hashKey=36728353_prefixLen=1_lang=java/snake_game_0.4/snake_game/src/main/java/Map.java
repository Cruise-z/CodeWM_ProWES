/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It handles boundary checks and collision detection with map boundaries.
 */
public class Map {
    // Default map dimensions
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param position the position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        
        return position.x >= 0 && position.x < WIDTH && 
               position.y >= 0 && position.y < HEIGHT;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries.
     *
     * @param snake the snake to check for collision
     * @return true if the snake's head is outside the map boundaries, false otherwise
     */
    public boolean checkBoundaryCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        java.awt.Point head = snake.getHead();
        return !isInBounds(head);
    }
    
    /**
     * Checks if the snake has collided with itself.
     *
     * @param snake the snake to check for self-collision
     * @return true if the snake has collided with itself, false otherwise
     */
    public boolean checkSelfCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        return snake.checkSelfCollision();
    }
    
    /**
     * Checks for any collision between the snake and the map (boundaries or self).
     *
     * @param snake the snake to check for collisions
     * @return true if any collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        return checkBoundaryCollision(snake) || checkSelfCollision(snake);
    }
}