/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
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
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
        this.snake = null;
    }
    
    /**
     * Sets the snake entity for collision checking.
     *
     * @param snake The snake entity to associate with this map
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }
    
    /**
     * Checks if a given position collides with the map boundaries or the snake.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Get the head position of the snake
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self-collision (snake collides with its own body)
        java.util.List<java.awt.Point> parts = snake.getParts();
        for (int i = 1; i < parts.size(); i++) {
            if (parts.get(i).equals(head)) {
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
     * Gets the snake parts for food generation validation.
     *
     * @return The list of snake parts
     */
    public java.util.List<java.awt.Point> getSnakeParts() {
        if (snake == null) {
            return new java.util.ArrayList<>();
        }
        return snake.getParts();
    }
}