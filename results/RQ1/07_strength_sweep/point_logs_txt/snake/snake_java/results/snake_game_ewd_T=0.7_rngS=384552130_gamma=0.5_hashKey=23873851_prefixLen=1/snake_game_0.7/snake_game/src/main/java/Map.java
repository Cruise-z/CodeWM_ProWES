/**
 * Map represents the game map where the snake moves and interacts with food.
 * It handles boundary checks and collision detection with snake body.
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
     * Checks if the snake has collided with the boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collision
        if (headX < 0 || headX >= width || headY < 0 || headY >= height) {
            return true;
        }
        
        // Check self collision (skip the head when checking body segments)
        int[][] body = snake.getBody();
        for (int i = 0; i < body.length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
                return true;
            }
        }
        
        return false;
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