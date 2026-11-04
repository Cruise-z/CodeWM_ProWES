/**
 * Map class represents the game map in the Snake game.
 * It handles map boundaries, collision detection, and generates random positions.
 */
public class Map {
    // Default map dimensions
    private static final int MAP_WIDTH = 20;
    private static final int MAP_HEIGHT = 20;
    
    // Map boundaries
    private final int width;
    private final int height;

    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = MAP_WIDTH;
        this.height = MAP_HEIGHT;
    }

    /**
     * Constructor with custom dimensions.
     *
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks for collisions between the snake and map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        Position head = snake.getHead();
        if (head.getX() < 0 || head.getX() >= width || head.getY() < 0 || head.getY() >= height) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }

    /**
     * Generates a random position within the map boundaries.
     *
     * @return Random Position within the map
     */
    public Position getRandomPosition() {
        int x = (int) (Math.random() * width);
        int y = (int) (Math.random() * height);
        return new Position(x, y);
    }

    /**
     * Gets the width of the map.
     *
     * @return Width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return Height of the map
     */
    public int getHeight() {
        return height;
    }
}