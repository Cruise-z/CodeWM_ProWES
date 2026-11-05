/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map boundaries or the snake itself.
 */
public class Map {
    // Dimensions of the game map
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Constructor for the Map class with specified dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake the snake to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head position of the snake
        int[] head = snake.getHead();
        
        // Check boundary collision
        if (head[0] < 0 || head[0] >= width || head[1] < 0 || head[1] >= height) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}