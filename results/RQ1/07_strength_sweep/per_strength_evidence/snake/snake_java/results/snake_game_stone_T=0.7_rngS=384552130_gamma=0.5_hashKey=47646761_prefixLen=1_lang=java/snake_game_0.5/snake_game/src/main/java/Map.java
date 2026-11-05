/**
 * Map class represents the game map and handles collision detection.
 * It defines the boundaries of the game area and checks for collisions.
 */
public class Map {
    // Default dimensions of the game map
    private static final int DEFAULT_WIDTH = 20;
    private static final int DEFAULT_HEIGHT = 20;
    
    // Width and height of the game map
    private final int width;
    private final int height;
    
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
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the boundaries of the map.
     * 
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @return true if the position is within the map boundaries, false otherwise
     */
    public boolean isValidPosition(int x, int y) {
        return x >= 0 && x < width && y >= 0 && y < height;
    }
    
    /**
     * Checks if the snake has collided with the boundaries of the map.
     * 
     * @param position the position to check for collision
     * @return true if collision detected with map boundary, false otherwise
     */
    public boolean checkBoundaryCollision(java.awt.Point position) {
        return position.x < 0 || position.x >= width || 
               position.y < 0 || position.y >= height;
    }
    
    /**
     * Checks if the snake has collided with anything (boundary or self).
     * 
     * @param position the position to check for collision
     * @return true if collision detected, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        return checkBoundaryCollision(position);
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