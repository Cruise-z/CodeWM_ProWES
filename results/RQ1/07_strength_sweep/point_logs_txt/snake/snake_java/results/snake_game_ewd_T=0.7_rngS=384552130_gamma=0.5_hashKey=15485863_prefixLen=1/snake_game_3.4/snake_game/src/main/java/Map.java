/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks if positions are occupied.
 */
public class Map {
    // Dimensions of the game map
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 20;
        this.height = 20;
    }
    
    /**
     * Checks if a given position collides with the map boundaries or with the snake.
     * 
     * @param snake the snake object to check collision against
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Check boundary collision
        java.awt.Point head = snake.getHead();
        if (head.x < 0 || head.x >= width || head.y < 0 || head.y >= height) {
            return true;
        }
        
        // Check self collision
        return snake.collidesWithSelf();
    }
    
    /**
     * Checks if a given position is occupied by the snake.
     * 
     * @param position the position to check
     * @return true if position is occupied, false otherwise
     */
    public boolean isOccupied(java.awt.Point position) {
        // Get snake body segments
        java.util.List<java.awt.Point> body = new java.util.ArrayList<>(position);
        body.addAll(position);
        
        // Check if any segment occupies the given position
        for (java.awt.Point segment : body) {
            if (segment.equals(position)) {
                return true;
            }
        }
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