/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks if positions are occupied.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private int width;
    private int height;
    
    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor initializes the map with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * This method should be called with the snake's body segments to determine
     * if a position is currently occupied.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // This method needs to be implemented with access to snake data
        // For now, we'll leave it as a placeholder since we don't have direct
        // access to snake segments here. In a full implementation, this would
        // check against the snake's body segments.
        // This is a simplified version that just returns false
        // In a real implementation, this would check against actual snake body
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collision
        if (!isValidPosition(headX, headY)) {
            return true;
        }
        
        // Check self collision (excluding the tail which will move)
        // We check all segments except the last one (tail)
        int[][] body = snake.getBody();
        int length = snake.getLength();
        
        // Start from index 1 to skip the head
        for (int i = 1; i < length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}