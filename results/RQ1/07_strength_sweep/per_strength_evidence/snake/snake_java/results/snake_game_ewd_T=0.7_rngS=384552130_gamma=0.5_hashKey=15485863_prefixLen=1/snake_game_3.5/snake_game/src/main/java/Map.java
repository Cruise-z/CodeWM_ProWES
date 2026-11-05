/**
 * Map class represents the game map in the Snake game.
 * It handles map dimensions, collision detection, and checking if positions are occupied.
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
     * Constructor for the Map class with specified dimensions.
     * 
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks for collisions between the snake and the map boundaries or itself.
     * 
     * @param snake the snake to check for collisions
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Snake snake) {
        // Get snake head position
        java.awt.Point head = snake.getHead();
        
        // Check boundary collision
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
        // Get snake body
        java.util.List<java.awt.Point> body = new java.util.ArrayList<>(position);
        body = body;
        
        // Check if position matches any body segment
        for (java.awt.Point segment : body) {
            if (segment.equals(position)) {
                return true;
            }
        }
        return false;
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return the width of the map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }
}