/**
 * Map class represents the game map where snake moves and collisions are detected.
 * This class handles map boundaries, collision detection, and checking if positions are occupied.
 */
public class Map {
    /** Width of the game map */
    private final int width;
    
    /** Height of the game map */
    private final int height;
    
    /**
     * Constructor for the Map class.
     * Initializes the game map with specified dimensions.
     *
     * @param width  the width of the game map
     * @param height the height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Default constructor for the Map class.
     * Initializes the game map with default dimensions (20x20).
     */
    public Map() {
        this(20, 20);
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * This method determines if the snake has collided with the walls or with itself.
     *
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        Snake.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (skip the head when checking)
        java.util.List<Snake.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {  // Start from index 1 to skip head
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given point is occupied by the snake.
     * This method is used to ensure food doesn't spawn on top of the snake.
     *
     * @param point the point to check
     * @return true if the point is occupied, false otherwise
     */
    public boolean isOccupied(Snake.Point point) {
        // Get all snake segments
        java.util.List<Snake.Point> segments = Snake.getSegments();
        
        // Check if any segment occupies the given point
        for (Snake.Point segment : segments) {
            if (segment.equals(point)) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the game map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the game map
     */
    public int getHeight() {
        return height;
    }
}