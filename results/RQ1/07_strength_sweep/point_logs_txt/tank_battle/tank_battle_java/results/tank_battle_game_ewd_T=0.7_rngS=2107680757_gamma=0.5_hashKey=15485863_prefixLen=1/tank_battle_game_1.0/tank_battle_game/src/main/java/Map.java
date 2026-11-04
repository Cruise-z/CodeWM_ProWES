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
     * Default constructor for Map class.
     * Initializes the map boundaries with default values.
     */
    public Map() {
        // Set default map boundaries
        this.minX = 0;
        this.minY = 0;
        this.maxX = 800;
        this.maxY = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(minX, minY, maxX - minX, maxY - minY);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= minX && x <= maxX && y >= minY && y <= maxY;
    }
    
    /**
     * Checks if a rectangle is completely within the map boundaries.
     * 
     * @param rect rectangle to check
     * @return true if rectangle is fully within boundaries, false otherwise
     */
    public boolean isRectangleInBounds(Rectangle rect) {
        return rect.getX() >= minX && 
               rect.getY() >= minY && 
               rect.getX() + rect.getWidth() <= maxX && 
               rect.getY() + rect.getHeight() <= maxY;
    }
}

/**
 * Rectangle class to represent boundaries.
 * This is a simple implementation for demonstration purposes.
 */
class Rectangle {
    private int x;
    private int y;
    private int width;
    private int height;
    
    /**
     * Constructor for Rectangle class.
     * 
     * @param x x coordinate of top-left corner
     * @param y y coordinate of top-left corner
     * @param width width of rectangle
     * @param height height of rectangle
     */
    public Rectangle(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the x coordinate of the rectangle.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the rectangle.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the rectangle.
     * 
     * @return width value
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the rectangle.
     * 
     * @return height value
     */
    public int getHeight() {
        return height;
    }
    
    /**
     * Checks if this rectangle contains a point.
     * 
     * @param pointX x coordinate of point
     * @param pointY y coordinate of point
     * @return true if point is contained, false otherwise
     */
    public boolean contains(int pointX, int pointY) {
        return pointX >= x && pointX <= x + width && 
               pointY >= y && pointY <= y + height;
    }
}