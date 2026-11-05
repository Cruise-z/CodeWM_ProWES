/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles boundary checks and collision detection with walls and snake body.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default constructor for the Map class */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if the given position is within the boundaries of the map.
     *
     * @param position The position to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isInBounds(Position position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if the snake has collided with the walls or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getPosition();
        
        // Check wall collision
        if (!isInBounds(head)) {
            return true;
        }
        
        // Check self collision (skip the head)
        for (int i = 1; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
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
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}