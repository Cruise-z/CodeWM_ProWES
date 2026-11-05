/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions between the snake and the map edges.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the game map
    private final int width;
    private final int height;
    
    /**
     * Constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for Map class with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collision between the snake and the map boundaries.
     * Also checks for self-collision (snake collides with its own body).
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position headPosition = snake.getHeadPosition();
        
        // Check boundary collision
        if (headPosition.x < 0 || headPosition.x >= width || 
            headPosition.y < 0 || headPosition.y >= height) {
            return true;
        }
        
        // Check self-collision (head collides with body)
        java.util.List<Snake.Position> bodyPositions = snake.getBodyPositions();
        for (int i = 1; i < bodyPositions.size(); i++) {
            if (headPosition.equals(bodyPositions.get(i))) {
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
}