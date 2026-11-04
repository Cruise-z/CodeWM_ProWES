/**
 * Map class represents the game map and contains boundaries information.
 * This class provides information about the game map boundaries.
 */
public class Map {
    
    /** Width of the game map */
    private static final int MAP_WIDTH = 800;
    
    /** Height of the game map */
    private static final int MAP_HEIGHT = 600;
    
    /** X coordinate of the map's left boundary */
    private static final int LEFT_BOUNDARY = 0;
    
    /** Y coordinate of the map's top boundary */
    private static final int TOP_BOUNDARY = 0;
    
    /** Right boundary of the map */
    private static final int RIGHT_BOUNDARY = MAP_WIDTH;
    
    /** Bottom boundary of the map */
    private static final int BOTTOM_BOUNDARY = MAP_HEIGHT;
    
    /**
     * Gets the boundaries of the game map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(LEFT_BOUNDARY, TOP_BOUNDARY, MAP_WIDTH, MAP_HEIGHT);
    }
}