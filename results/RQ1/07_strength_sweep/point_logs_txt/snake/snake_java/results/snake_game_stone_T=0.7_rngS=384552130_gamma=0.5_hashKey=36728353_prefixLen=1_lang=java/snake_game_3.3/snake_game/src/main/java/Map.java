/**
 * Map class represents the game map that defines boundaries and collision areas.
 * It handles collision detection and provides map dimensions.
 */
public class Map {
    /** The width of the game map */
    private final int width;
    
    /** The height of the game map */
    private final int height;
    
    /** Default map width */
    private static final int DEFAULT_WIDTH = 20;
    
    /** Default map height */
    private static final int DEFAULT_HEIGHT = 20;
    
    /**
     * Default constructor initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }
    
    /**
     * Constructor that allows specifying custom dimensions for the map.
     *
     * @param width the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }
    
    /**
     * Checks if a given position is within the map boundaries.
     *
     * @param position the position to check
     * @return true if the position is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(Position position) {
        return position.getX() >= 0 && 
               position.getX() < width && 
               position.getY() >= 0 && 
               position.getY() < height;
    }
    
    /**
     * Checks if a given position collides with the map boundaries.
     *
     * @param position the position to check
     * @return true if the position collides with boundaries, false otherwise
     */
    public boolean checkBoundaryCollision(Position position) {
        return !isWithinBoundaries(position);
    }
    
    /**
     * Checks if a given position collides with the map boundaries or other obstacles.
     * In this basic implementation, it only checks boundaries.
     *
     * @param position the position to check
     * @return true if collision occurs, false otherwise
     */
    public boolean checkCollision(Position position) {
        return checkBoundaryCollision(position);
    }
    
    /**
     * Gets the width of the map.
     *
     * @return the width
     */
    public int getWidth() {
        return width;
    }
    
    /**
     * Gets the height of the map.
     *
     * @return the height
     */
    public int getHeight() {
        return height;
    }
}