/**
 * Map class represents the game map defining boundaries and collision areas.
 * It handles map dimensions and collision detection logic.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Constructor for the Map class.
     * Initializes the map with specified width and height.
     * 
     * @param width The width of the map
     * @param height The height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     * 
     * @param position The position to check
     * @return true if position is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(java.awt.Point position) {
        if (position == null) {
            return false;
        }
        
        return position.x >= 0 && position.x < width && 
               position.y >= 0 && position.y < height;
    }
    
    /**
     * Checks if a given position is occupied by any part of the snake.
     * 
     * @param position The position to check
     * @return true if position is occupied, false otherwise
     */
    public boolean isPositionOccupied(java.awt.Point position) {
        // This method would typically check against snake segments
        // For now, we assume no occupation as this is a placeholder
        // In a full implementation, this would check against Snake's segments
        return false;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake The snake to check for collisions
     * @return true if collision occurred, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        if (snake == null) {
            return false;
        }
        
        // Check boundary collision
        java.awt.Point head = snake.getHead();
        if (!isWithinBoundaries(head)) {
            return true;
        }
        
        // Check self collision
        return snake.checkSelfCollision();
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