/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default width and height of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width of the map
    private final int width;
    
    // Height of the map
    private final int height;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor that allows specifying custom dimensions for the map.
     * 
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the bounds of the map.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check if head is outside map boundaries
        if (!isValidPosition(headX, headY)) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        int[][] body = snake.getBody();
        for (int i = 1; i < body.length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
                return true;
            }
        }
        
        // No collision detected
        return false;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
}