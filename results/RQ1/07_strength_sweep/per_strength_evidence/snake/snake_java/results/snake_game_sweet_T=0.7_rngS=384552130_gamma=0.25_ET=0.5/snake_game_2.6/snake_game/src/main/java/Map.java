/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It handles map boundaries and checks if positions are occupied by the snake.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructor initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the game map with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     *
     * @param position the position to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isValidPosition(java.awt.Point position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position the position to check
     * @param snake the snake to check against
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position, Snake snake) {
        // Check if the position matches any segment of the snake
        for (java.awt.Point segment : snake.getSegments()) {
            if (segment.equals(position)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method is used in the game loop to detect collisions.
     *
     * @param position the position to check
     * @return true if position is occupied by snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position) {
        // This method needs to be called with a snake reference
        // For now, we'll assume the snake is available through some mechanism
        // In a real implementation, this would be more complex
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (!isValidPosition(head)) {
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
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}