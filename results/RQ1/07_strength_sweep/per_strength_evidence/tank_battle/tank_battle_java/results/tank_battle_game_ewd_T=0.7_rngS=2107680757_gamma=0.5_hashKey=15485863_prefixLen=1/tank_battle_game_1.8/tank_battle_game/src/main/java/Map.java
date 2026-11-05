/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int minX;
    private int minY;
    private int maxX;
    private int maxY;
    
    /**
     * Default constructor initializes the map with default boundaries.
     * The map is 800x600 pixels.
     */
    public Map() {
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
}

/**
 * Rectangle class to represent rectangular boundaries.
 * This is a simple implementation for boundary checking.
 */
class Rectangle {
    private int x;
    private int y;
    private int width;
    private int height;
    
    /**
     * Constructor to initialize a rectangle with specified position and size.
     * 
     * @param x x coordinate of top-left corner
     * @param y y coordinate of top-left corner
     * @param width width of the rectangle
     * @param height height of the rectangle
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
     * @param pointX x coordinate of the point
     * @param pointY y coordinate of the point
     * @return true if the point is inside the rectangle, false otherwise
     */
    public boolean contains(int pointX, int pointY) {
        return pointX >= x && pointX <= x + width && pointY >= y && pointY <= y + height;
    }
}