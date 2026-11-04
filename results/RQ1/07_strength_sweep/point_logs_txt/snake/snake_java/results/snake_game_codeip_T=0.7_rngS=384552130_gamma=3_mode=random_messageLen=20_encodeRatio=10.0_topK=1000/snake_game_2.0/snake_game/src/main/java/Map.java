/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default width and height of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width of the game map
    private final int width;
    
    // Height of the game map
    private final int height;
    
    /**
     * Constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     *
     * @param width  Width of the game map
     * @param height Height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given position is within the bounds of the map.
     *
     * @param position Position to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(Snake.Position position) {
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (!isWithinBounds(snake.getHeadPosition())) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
}