/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default width of the game map
    private static final int DEFAULT_WIDTH = 20;
    
    // Default height of the game map
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width of the game map
    private final int width;
    
    // Height of the game map
    private final int height;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }
    
    /**
     * Constructor that allows specifying custom map dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given position is within the bounds of the map.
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
     * This method determines if the game should end due to a collision.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        int[] head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (!isWithinBounds(head[0], head[1])) {
            return true;
        }
        
        // Check if head collides with any body segment (excluding the head itself)
        int[][] body = snake.getBody();
        for (int i = 1; i < body.length; i++) {
            if (head[0] == body[i][0] && head[1] == body[i][1]) {
                return true;
            }
        }
        
        // No collision detected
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