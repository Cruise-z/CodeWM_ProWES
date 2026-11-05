/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private int width;
    private int height;
    
    // Default map size
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;

    /**
     * Constructor initializes the map with default dimensions.
     */
    public Map() {
        this(DEFAULT_WIDTH, DEFAULT_HEIGHT);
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
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return a rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, this.width, this.height);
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
     * Sets the width of the map.
     * 
     * @param width the new width of the map
     */
    public void setWidth(int width) {
        this.width = width;
    }

    /**
     * Gets the height of the map.
     * 
     * @return the height of the map
     */
    public int getHeight() {
        return height;
    }

    /**
     * Sets the height of the map.
     * 
     * @param height the new height of the map
     */
    public void setHeight(int height) {
        this.height = height;
    }
}