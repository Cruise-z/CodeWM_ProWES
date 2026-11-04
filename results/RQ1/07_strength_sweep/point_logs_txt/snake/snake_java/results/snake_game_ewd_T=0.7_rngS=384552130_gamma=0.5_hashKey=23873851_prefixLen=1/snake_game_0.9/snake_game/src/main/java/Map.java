/**
 * Map represents the game map in the Snake game.
 * It defines the boundaries of the game area and handles collision detection.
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
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given position is within the boundaries of the map.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        
        // Check boundary collision
        if (!isWithinBounds(head[0], head[1])) {
            return true;
        }
        
        // Check self-collision (head collides with any body segment)
        int[][] body = snake.getBody();
        for (int i = 0; i < body.length; i++) {
            if (head[0] == body[i][0] && head[1] == body[i][1]) {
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
}