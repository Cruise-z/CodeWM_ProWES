/**
 * Map class represents the game map where the snake moves and collisions are detected.
 * It provides methods to check for collisions and manage the game boundaries.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** The list of snake segments to check against for collisions */
    private java.util.List<java.awt.Point> snakeSegments;
    
    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions and empty snake segments list.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
        this.snakeSegments = new java.util.ArrayList<>();
    }
    
    /**
     * Checks if the given snake has collided with the map boundaries or itself.
     *
     * @param snake The snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (skip the head segment)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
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
     * Gets the snake segments for collision checking.
     *
     * @return List of snake segments
     */
    public java.util.List<java.awt.Point> getSnakeSegments() {
        return new java.util.ArrayList<>(snakeSegments);
    }
}