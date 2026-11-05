/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The snake entity to check against for collisions */
    private Snake snake;

    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.snake = null;
    }

    /**
     * Sets the snake for collision checking.
     *
     * @param snake the snake entity to associate with this map
     */
    public void setSnake(Snake snake) {
        this.snake = snake;
    }

    /**
     * Checks for collisions between the snake and map boundaries or itself.
     *
     * @param snake the snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (excluding head)
        for (Position segment : snake.getBody()) {
            if (head.equals(segment)) {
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

    /**
     * Gets the current head position of the snake.
     *
     * @return the head position of the snake
     */
    public Position getSnakeHead() {
        return snake.getHead();
    }

    /**
     * Gets the body segments of the snake.
     *
     * @return the body segments of the snake
     */
    public java.util.List<Position> getSnakeBody() {
        return snake.getBody();
    }
}