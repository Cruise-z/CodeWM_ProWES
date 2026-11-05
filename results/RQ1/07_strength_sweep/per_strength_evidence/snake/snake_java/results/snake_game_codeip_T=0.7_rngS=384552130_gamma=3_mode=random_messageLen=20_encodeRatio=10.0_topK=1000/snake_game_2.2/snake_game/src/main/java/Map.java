/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private int width;
    
    /** The height of the game map */
    private int height;
    
    /** Default width of the game map */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default height of the game map */
    private static final int DEFAULT_HEIGHT = 20;

    /**
     * Default constructor for Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor for Map class with specified dimensions.
     *
     * @param width the width of the game map
     * @param height the height of the game map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check for collision
     * @return true if the position is outside the map boundaries, false otherwise
     */
    public boolean checkCollision(java.awt.Point position) {
        return position.x < 0 || position.x >= width || position.y < 0 || position.y >= height;
    }
    
    /**
     * Gets the width of the game map.
     *
     * @return the width of the game map
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the game map.
     *
     * @return the height of the game map
     */
    public int getHeight() {
        return height;
    }
}