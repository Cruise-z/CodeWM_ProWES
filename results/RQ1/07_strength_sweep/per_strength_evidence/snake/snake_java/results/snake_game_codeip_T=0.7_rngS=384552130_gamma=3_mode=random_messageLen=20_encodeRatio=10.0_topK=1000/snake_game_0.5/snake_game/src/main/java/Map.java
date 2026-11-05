/**
 * Map class represents the game map in the Snake game.
 * It handles map boundaries, collision detection, and checking if positions are occupied.
 */
public class Map {
    // Default map dimensions
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Map dimensions
    private int width;
    private int height;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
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
     * Checks if a given point is within the boundaries of the map.
     *
     * @param point The point to check
     * @return true if the point is within map boundaries, false otherwise
     */
    public boolean isValidPosition(java.awt.Point point) {
        return point.x >= 0 && point.x < width && point.y >= 0 && point.y < height;
    }

    /**
     * Checks if a given point collides with the snake's body.
     * This method checks if the point is occupied by any segment of the snake.
     *
     * @param snake The snake to check against
     * @return true if the point collides with snake body, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        java.awt.Point head = snake.getHead();
        
        // Check if head hits the boundary
        if (!isValidPosition(head)) {
            return true;
        }
        
        // Check if head collides with body (excluding head itself)
        java.util.List<java.awt.Point> body = snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            if (head.equals(body.get(i))) {
                return true;
            }
        }
        
        return false;
    }

    /**
     * Checks if a given position is occupied by any part of the snake.
     *
     * @param position The position to check
     * @return true if the position is occupied, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // This method is primarily used by Food to avoid placing food on snake
        // For a full implementation, we'd need access to snake body
        // But for now, we'll assume no occupation check is needed here
        // In a more complete implementation, this would check against snake body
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