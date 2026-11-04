/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Default constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return A rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, this.width, this.height);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x The x-coordinate to check
     * @param y The y-coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Gets the width of the map.
     * 
     * @return The width of the map
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the map.
     * 
     * @return The height of the map
     */
    public int getHeight() {
        return this.height;
    }
}

/**
 * Rectangle class to represent boundaries.
 * This is a simple implementation for boundary checking.
 */
class Rectangle {
    private int x;
    private int y;
    private int width;
    private int height;
    
    /**
     * Constructor for Rectangle.
     * 
     * @param x The x-coordinate of the top-left corner
     * @param y The y-coordinate of the top-left corner
     * @param width The width of the rectangle
     * @param height The height of the rectangle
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
     * @param pointX The x-coordinate of the point
     * @param pointY The y-coordinate of the point
     * @return true if the point is within the rectangle, false otherwise
     */
    public boolean contains(int pointX, int pointY) {
        return pointX >= this.x && 
               pointX <= this.x + this.width && 
               pointY >= this.y && 
               pointY <= this.y + this.height;
    }
    
    /**
     * Gets the x-coordinate of the top-left corner.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the top-left corner.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the rectangle.
     * 
     * @return The width
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the height of the rectangle.
     * 
     * @return The height
     */
    public int getHeight() {
        return this.height;
    }
}