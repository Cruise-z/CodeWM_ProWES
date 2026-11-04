/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the map dimensions.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if the given position is within the bounds of the map.
     *
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isInBounds(java.awt.Point position) {
        return position.x >= 0 && position.x < WIDTH && position.y >= 0 && position.y < HEIGHT;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check if snake head is out of bounds
        java.awt.Point head = snake.getHead();
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check if snake collides with itself
        return snake.checkSelfCollision();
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