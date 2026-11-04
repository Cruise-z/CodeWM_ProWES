/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Constructor initializes the map boundaries.
     * Sets default boundaries for a standard game map.
     */
    public Map() {
        // Set default map boundaries
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;  // Default width
        this.maxY = 600;  // Default height
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
}

/**
 * Rectangle class to represent boundaries.
 * This is a simple implementation for the purpose of this exercise.
 */
class Rectangle {
    private int x;
    private int y;
    private int width;
    private int height;
    
    /**
     * Constructor for Rectangle.
     * 
     * @param x the x coordinate of the top-left corner
     * @param y the y coordinate of the top-left corner
     * @param width the width of the rectangle
     * @param height the height of the rectangle
     */
    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a point is contained within this rectangle.
     * 
     * @param px the x coordinate of the point
     * @param py the y coordinate of the point
     * @return true if the point is contained, false otherwise
     */
    public boolean contains(int px, int py) {
        return px >= x && px <= x + width && py >= y && py <= y + height;
    }
}