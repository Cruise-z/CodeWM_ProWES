/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 20;
    
    /** The height of the game map */
    private static final int HEIGHT = 20;
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param position the position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(Position position) {
        return position.getX() >= 0 && position.getX() < WIDTH &&
               position.getY() >= 0 && position.getY() < HEIGHT;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check collisions for
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (!isWithinBounds(snake.getHead())) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return HEIGHT;
    }
}