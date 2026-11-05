/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and checks if positions are occupied by the snake.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default map dimensions */
    private static final int DEFAULT_WIDTH = 20;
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
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean isOutOfBounds(java.awt.Point position) {
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
    }

    /**
     * Checks if a given position is occupied by the snake.
     *
     * @param position the position to check
     * @param snake the snake to check against
     * @return true if the position is occupied by the snake, false otherwise
     */
    public boolean isOccupiedBySnake(java.awt.Point position, Snake snake) {
        // Check if the position matches any body segment of the snake
        for (java.awt.Point segment : snake.getBody()) {
            if (segment.equals(position)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (isOutOfBounds(head)) {
            return true;
        }
        
        // Check self-collision (excluding the tail since it will move)
        java.awt.Point headCopy = new java.awt.Point(head);
        for (int i = 1; i < snake.getBody().size(); i++) {
            if (snake.getBody().get(i).equals(headCopy)) {
                return true;
            }
        }
        
        return false;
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