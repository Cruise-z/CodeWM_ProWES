/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides information about the map dimensions.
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
     * @param width  The width of the game map
     * @param height The height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given point collides with the boundaries of the map.
     *
     * @param point The point to check for boundary collision
     * @return true if the point is outside the map boundaries, false otherwise
     */
    public boolean isCollisionWithBoundary(java.awt.Point point) {
        return point.x < 0 || point.x >= this.width || point.y < 0 || point.y >= this.height;
    }
    
    /**
     * Checks if a given point collides with any segment of the snake.
     *
     * @param point The point to check for collision with snake
     * @return true if the point collides with the snake, false otherwise
     */
    public boolean isCollisionWithSnake(java.awt.Point point) {
        // This method would typically receive the snake's segments to check against
        // For now, we'll assume it's called in a context where the snake is available
        // Implementation depends on how snake segments are accessible
        return false; // Placeholder implementation
    }
    
    /**
     * Checks if a given point collides with any obstacle or boundary.
     * This method combines boundary and snake collision checks.
     *
     * @param point The point to check for collision
     * @return true if the point collides with any obstacle or boundary, false otherwise
     */
    public boolean checkCollision(java.awt.Point point) {
        return isCollisionWithBoundary(point) || isCollisionWithSnake(point);
    }
    
    /**
     * Checks if a given snake collides with the boundaries of the map or itself.
     * This method is used in the game loop to detect game over conditions.
     *
     * @param snake The snake to check for collisions
     * @return true if the snake collides with boundaries or itself, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake's head position
        java.awt.Point head = snake.getHead();
        
        // Check if head collides with boundaries
        if (isCollisionWithBoundary(head)) {
            return true;
        }
        
        // Check if head collides with any part of the snake body (excluding head)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) { // Start from index 1 to skip head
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