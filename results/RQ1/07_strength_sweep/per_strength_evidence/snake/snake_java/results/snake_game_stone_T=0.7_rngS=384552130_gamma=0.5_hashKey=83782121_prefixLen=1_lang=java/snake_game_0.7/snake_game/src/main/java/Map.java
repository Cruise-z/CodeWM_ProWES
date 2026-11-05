/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    // Map boundaries
    private int width;
    private int height;

    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = WIDTH;
        this.height = HEIGHT;
    }

    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if the snake collides with the map boundaries.
     *
     * @param snake The snake to check collision with
     * @return true if collision occurs with boundaries, false otherwise
     */
    public boolean checkBoundaryCollision(Snake snake) {
        int headX = snake.getHeadX();
        int headY = snake.getHeadY();
        
        // Check if snake head goes out of bounds
        return (headX < 0 || headX >= width || headY < 0 || headY >= height);
    }

    /**
     * Checks if the snake collides with itself.
     *
     * @param snake The snake to check collision with
     * @return true if collision occurs with itself, false otherwise
     */
    public boolean checkSelfCollision(Snake snake) {
        int headX = snake.getHeadX();
        int headY = snake.getHeadY();
        
        // Check if snake head collides with any body segment (excluding head)
        for (int i = 1; i < snake.getLength(); i++) {
            if (snake.getBodySegmentX(i) == headX && snake.getBodySegmentY(i) == headY) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Checks for collisions between the snake and the map.
     * This includes boundary collisions and self-collisions.
     *
     * @param snake The snake to check collisions for
     * @return true if any collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        return checkBoundaryCollision(snake) || checkSelfCollision(snake);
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