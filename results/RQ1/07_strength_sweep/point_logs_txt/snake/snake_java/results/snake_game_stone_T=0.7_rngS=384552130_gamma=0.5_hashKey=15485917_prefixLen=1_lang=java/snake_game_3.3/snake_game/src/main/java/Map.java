/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;

    /**
     * Constructor for Map.
     * Initializes the map with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Default constructor for Map.
     * Initializes the map with default dimensions (20x20).
     */
    public Map() {
        this(20, 20);
    }

    /**
     * Checks if the given position is within the map boundaries.
     *
     * @param position the position to check
     * @return true if position is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(Snake.Position position) {
        return position.x >= 0 && position.x < width && position.y >= 0 && position.y < height;
    }

    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        if (!isWithinBounds(snake.getHead())) {
            return true;
        }
        
        // Check self collision (skip the head)
        for (int i = 1; i < snake.getBody().size(); i++) {
            if (snake.getHead().equals(snake.getBody().get(i))) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the width of the map.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}