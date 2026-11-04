/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods to check for collisions.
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
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     * 
     * @param width The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.snake = null;
    }
    
    /**
     * Sets the snake on the map.
     * 
     * @param snake The snake to place on the map
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    /**
     * Gets the snake currently on the map.
     * 
     * @return The snake entity
     */
    public Snake getSnake() {
        return this.snake;
    }
    
    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return this.height;
    }
    
    /**
     * Checks if the given point is within the bounds of the map.
     * 
     * @param point The point to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(java.awt.Point point) {
        return point.x >= 0 && point.x < this.width && point.y >= 0 && point.y < this.height;
    }
    
    /**
     * Checks for collisions between the snake and various elements on the map.
     * This includes wall collisions and self-collision.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check if snake head hits the wall
        java.awt.Point head = snake.getHead();
        if (!isWithinBounds(head)) {
            return true;
        }
        
        // Check if snake collides with itself
        if (snake.collidesWithSelf()) {
            return true;
        }
        
        return false;
    }
}