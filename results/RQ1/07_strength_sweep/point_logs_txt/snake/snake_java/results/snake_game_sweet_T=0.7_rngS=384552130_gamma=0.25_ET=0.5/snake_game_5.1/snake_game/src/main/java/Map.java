/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * This class manages the boundaries of the game area and provides methods for collision detection.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity on the map */
    private Snake snake;
    
    /**
     * Constructor for Map class.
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
     * Checks for collisions between the snake and various elements on the map.
     * This includes checking for wall collisions and self-collisions.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check for wall collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check for self collision (excluding the head)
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