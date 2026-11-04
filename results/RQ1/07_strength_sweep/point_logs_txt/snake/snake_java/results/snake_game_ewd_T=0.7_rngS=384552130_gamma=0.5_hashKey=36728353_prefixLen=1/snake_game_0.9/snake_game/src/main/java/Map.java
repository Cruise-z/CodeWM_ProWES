/**
 * Map represents the game arena where the snake moves and interacts with food.
 * It defines the boundaries of the game and handles collision detection.
 */
public class Map {
    /** The width of the game map in cells */
    private int width;
    
    /** The height of the game map in cells */
    private int height;
    
    /** The default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** The default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;
    
    /** The initial snake position on the map */
    private static final java.awt.Point INITIAL_SNAKE_POSITION = new java.awt.Point(10, 10);
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if the given position collides with the map boundaries or the snake.
     *
     * @param snake The snake to check for collisions
     * @return true if there is a collision, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head is outside the map boundaries
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check if head collides with any part of the snake body (excluding the head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(int x, int y) {
        // This method would typically check against the snake's body
        // For now, we'll assume it's not occupied unless we have access to snake data
        // In a full implementation, this would check against snake body positions
        return false;
    }
    
    /**
     * Checks if a given position is the initial snake position.
     *
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the position is the initial snake position, false otherwise
     */
    public boolean isInitialSnakePosition(int x, int y) {
        return (x == INITIAL_SNAKE_POSITION.x && y == INITIAL_SNAKE_POSITION.y);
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
    
    /**
     * Gets the initial snake position.
     *
     * @return The initial snake position as a Point object
     */
    public java.awt.Point getInitialSnakePosition() {
        return INITIAL_SNAKE_POSITION;
    }
}