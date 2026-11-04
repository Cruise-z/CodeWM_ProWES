/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides collision detection functionality.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     * 
     * @param position The position to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(Position position) {
        return position.getX() >= 0 && position.getX() < width && 
               position.getY() >= 0 && position.getY() < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (!isWithinBounds(snake.getHead())) {
            return true;
        }
        
        // Check self collision (head collides with body)
        for (Position segment : snake.getBody()) {
            if (snake.getHead().equals(segment)) {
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