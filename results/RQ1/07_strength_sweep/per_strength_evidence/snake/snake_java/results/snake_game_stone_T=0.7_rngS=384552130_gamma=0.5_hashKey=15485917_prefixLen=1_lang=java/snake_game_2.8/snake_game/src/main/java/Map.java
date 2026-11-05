/**
 * Map class represents the game map that defines boundaries and collision areas.
 * This class handles map dimensions and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor for the Map class with custom dimensions.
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
     * @param snake the snake to check collisions for
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (excluding the head)
        for (int i = 0; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the width of the game map.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the head position of the snake.
     * This is a helper method for Food generation to avoid direct dependency.
     *
     * @return the snake's head position
     */
    public Position getSnakeHead() {
        // This method is intentionally left unimplemented as it requires
        // access to Snake instance which creates circular dependency.
        // In a real implementation, this would need to be handled differently,
        // perhaps through a callback or interface.
        throw new UnsupportedOperationException("This method is not implemented in this version");
    }

    /**
     * Gets the body positions of the snake.
     * This is a helper method for Food generation to avoid direct dependency.
     *
     * @return the snake's body positions
     */
    public java.util.List<Position> getSnakeBody() {
        // This method is intentionally left unimplemented as it requires
        // access to Snake instance which creates circular dependency.
        // In a real implementation, this would need to be handled differently,
        // perhaps through a callback or interface.
        throw new UnsupportedOperationException("This method is not implemented in this version");
    }
}