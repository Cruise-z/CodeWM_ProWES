/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about map dimensions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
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
     * Checks if a given point collides with the map boundaries.
     * A collision occurs if the point is outside the map dimensions.
     *
     * @param point The point to check for boundary collision
     * @return true if the point collides with map boundaries, false otherwise
     */
    public boolean checkBoundaryCollision(java.awt.Point point) {
        return point.x < 0 || point.x >= this.width || point.y < 0 || point.y >= this.height;
    }
    
    /**
     * Checks if a given point collides with any snake segment.
     * This method iterates through all snake segments to detect collisions.
     *
     * @param point The point to check for collision with snake
     * @return true if the point collides with any snake segment, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point point) {
        // This method would typically receive the snake as a parameter
        // For now, we'll assume it's checking against a predefined snake
        // In a real implementation, this would be passed from the Game class
        
        // Placeholder implementation - in a full implementation,
        // this would check against actual snake segments
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the game map.
     * This includes both boundary collisions and collisions with snake segments.
     *
     * @param snake The snake to check for collisions
     * @return true if a collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the head of the snake
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (checkBoundaryCollision(head)) {
            return true;
        }
        
        // Check collision with snake body (excluding head)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {  // Start from index 1 to skip head
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return The width of the game map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return The height of the game map
     */
    public int getHeight() {
        return this.height;
    }
}