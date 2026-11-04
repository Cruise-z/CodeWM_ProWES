/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * This class manages the boundaries of the game area and provides collision detection.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity for collision checking */
    private Snake snake;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions and no snake reference.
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
     * Sets the snake reference for collision detection.
     * 
     * @param snake The snake entity to reference
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        Snake.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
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
     * Gets the snake segments for food generation validation.
     * 
     * @return A list of snake segments
     */
    public java.util.List<Snake.Point> getSnakeSegments() {
        if (snake != null) {
            return snake.getSegments();
        }
        return new java.util.ArrayList<>();
    }
}