/**
 * Map class represents the game map and contains boundaries information.
 * This class provides information about the playable area of the game.
 */
public class Map {
    
    /** Width of the game map */
    private static final int MAP_WIDTH = 800;
    
    /** Height of the game map */
    private static final int MAP_HEIGHT = 600;
    
    /** X coordinate of the top-left corner of the map */
    private static final int MAP_X = 0;
    
    /** Y coordinate of the top-left corner of the map */
    private static final int MAP_Y = 0;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(MAP_X, MAP_Y, MAP_WIDTH, MAP_HEIGHT);
    }
}