/**
 * Map represents the game map in the Snake game.
 * It handles the boundaries of the game area and collision detection.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private final int width;
    private final int height;

    /**
     * Initializes the game map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Initializes the game map with specified dimensions.
     *
     * @param width  The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if the snake has collided with the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collisions
        if (headX < 0 || headX >= width || headY < 0 || headY >= height) {
            return true;
        }
        
        // Check self-collision (head collides with any body segment)
        int[][] body = snake.getBody();
        for (int i = 1; i < body.length; i++) {
            if (headX == body[i][0] && headY == body[i][1]) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the width of the map.
     *
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the map.
     *
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }
}