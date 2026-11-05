/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;

    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }

    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if a collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        Snake.Position head = snake.getHeadPosition();
        
        // Check boundary collision
        if (head.getX() < 0 || head.getX() >= width || 
            head.getY() < 0 || head.getY() >= height) {
            return true;
        }
        
        // Check self collision (excluding the head)
        for (int i = 0; i < snake.getBody().size(); i++) {
            Snake.Position bodySegment = snake.getBody().get(i);
            if (head.equals(bodySegment)) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Gets the width of the game map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return width;
    }

    /**
     * Gets the height of the game map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return height;
    }

    /**
     * Gets the center position of the map.
     * 
     * @return The center position
     */
    public Snake.Position getCenter() {
        int centerX = width / 2;
        int centerY = height / 2;
        return new Snake.Position(centerX, centerY);
    }
}