/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It defines the boundaries of the game area and provides methods to check for collisions.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;

    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
    }

    /**
     * Constructor for the Map class with specified dimensions.
     *
     * @param width The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Checks if the snake has collided with the walls or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        Position head = snake.getPosition();
        
        // Check wall collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (excluding the head)
        for (int i = 1; i < snake.getBody().size(); i++) {
            if (head.equals(snake.getBody().get(i))) {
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
}