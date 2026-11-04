/**
 * Map represents the game map where the snake moves and interacts with food.
 * It handles map boundaries and collision detection logic.
 */
public class Map {
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    private int width;
    private int height;
    
    /**
     * Initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Initializes the game map with specified dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        int[] head = snake.getHead();
        
        // Check boundary collision
        if (head[0] < 0 || head[0] >= width || head[1] < 0 || head[1] >= height) {
            return true;
        }
        
        // Check self collision (head collides with any body segment)
        for (int[] segment : snake.getBody()) {
            if (head[0] == segment[0] && head[1] == segment[1]) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Gets the body segments of the snake.
     * Note: This method is added to support collision detection with snake body.
     *
     * @return the body segments of the snake
     */
    public int[][] getBody() {
        // This method would normally be provided by the Snake class
        // For now, we'll return an empty array as placeholder
        // In a real implementation, this would require a different design approach
        return new int[0][0];
    }
}