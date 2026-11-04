/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default map dimensions
    private static final int WIDTH = 20;
    private static final int HEIGHT = 20;
    
    // Map boundaries
    private final int width;
    private final int height;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = WIDTH;
        this.height = HEIGHT;
    }

    /**
     * Constructor initializes the map with specified dimensions.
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
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check boundary collision
        if (headX < 0 || headX >= width || headY < 0 || headY >= height) {
            return true;
        }
        
        // Check self collision (skip the head segment)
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