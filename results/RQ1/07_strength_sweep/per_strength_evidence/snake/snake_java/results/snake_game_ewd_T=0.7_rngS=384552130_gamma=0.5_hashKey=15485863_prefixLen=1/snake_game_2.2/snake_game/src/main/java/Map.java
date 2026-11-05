/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions
 * between the snake and the map edges or itself.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map width and height
    private final int width;
    private final int height;

    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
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
     * Checks for collision between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collision
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        int[] head = snake.getHead();
        int headX = head[0];
        int headY = head[1];
        
        // Check collision with map boundaries
        if (headX < 0 || headX >= width || headY < 0 || headY >= height) {
            return true;
        }
        
        // Check collision with snake's own body
        // Skip the head as it's allowed to be at the same position as the head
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