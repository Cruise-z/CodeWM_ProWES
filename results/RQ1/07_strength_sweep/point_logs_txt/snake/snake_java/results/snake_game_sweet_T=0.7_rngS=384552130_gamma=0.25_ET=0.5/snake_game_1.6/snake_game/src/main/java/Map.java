/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods for collision detection.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity on the map */
    private Snake snake;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions and no snake.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }
    
    /**
     * Sets the snake on the map.
     * This is used to provide the map with a reference to the snake for collision detection.
     *
     * @param snake The snake to place on the map
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    /**
     * Checks if a given point is within the boundaries of the map.
     *
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }
    
    /**
     * Checks if the snake has collided with the walls or itself.
     * This method determines if the game should end based on collision detection.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check if the head is outside the map boundaries
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check if the head collides with any body segment
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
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
     * Gets the snake on the map.
     *
     * @return The snake entity
     */
    public Snake getSnake() {
        return snake;
    }
}