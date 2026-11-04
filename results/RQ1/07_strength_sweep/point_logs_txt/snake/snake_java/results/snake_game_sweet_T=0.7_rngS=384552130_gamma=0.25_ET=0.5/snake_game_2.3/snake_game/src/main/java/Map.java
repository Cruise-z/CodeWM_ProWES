/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods for checking collisions and managing the game boundaries.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity on the map */
    private Snake snake;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions and no snake.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width the width of the game map
     * @param height the height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.snake = null;
    }
    
    /**
     * Sets the snake entity on the map.
     *
     * @param snake the snake to set on the map
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collisions
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision (skip the head segment)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (segments.get(i).equals(head)) {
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
    
    /**
     * Gets the snake segments from the snake entity.
     *
     * @return list of snake segments
     */
    public java.util.List<java.awt.Point> getSnakeSegments() {
        if (snake != null) {
            return snake.getSegments();
        }
        return new java.util.ArrayList<>();
    }
}