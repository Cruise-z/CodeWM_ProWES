/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    
    /**
     * Default constructor for Map class.
     * Initializes map with default dimensions.
     */
    public Map() {
        this.width = 800;
        this.height = 600;
    }
    
    /**
     * Constructor for Map class with specified dimensions.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The rectangle represents the playable area of the game.
     *
     * @return a rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(0, 0, this.width, this.height);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return getBoundaries().contains(x, y);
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