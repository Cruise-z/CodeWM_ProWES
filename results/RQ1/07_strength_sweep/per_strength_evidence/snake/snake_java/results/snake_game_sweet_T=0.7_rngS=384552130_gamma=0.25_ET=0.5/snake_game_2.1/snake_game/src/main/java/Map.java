/**
 * Map class represents the game map where snake moves and collisions are detected.
 * It handles map boundaries and checks if positions are occupied by the snake.
 */
public class Map {
    /** Width of the game map */
    private int width;
    
    /** Height of the game map */
    private int height;
    
    /** Default constructor for the Map class */
    public Map() {
        // Set default map dimensions
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if a given position collides with the map boundaries or snake segments.
     *
     * @param snake the snake entity to check against
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get the snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision (skip the head when checking)
        java.util.List<java.awt.Point> segments = snake.getSegments();
        for (int i = 1; i < segments.size(); i++) {
            if (head.equals(segments.get(i))) {
                return true;
            }
        }
        
        return false;
    }
    
    /**
     * Checks if a given position is occupied by any snake segment.
     *
     * @param position the position to check
     * @return true if position is occupied, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // This method would typically check against snake segments
        // For now, we'll assume no occupation checking is needed here
        // In a full implementation, this would iterate through snake segments
        return false;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}