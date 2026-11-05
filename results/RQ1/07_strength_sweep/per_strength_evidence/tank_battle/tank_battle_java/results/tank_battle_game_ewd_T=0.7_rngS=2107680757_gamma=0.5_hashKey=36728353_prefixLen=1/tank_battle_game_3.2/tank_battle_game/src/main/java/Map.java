/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    /** The width of the game map */
    private static final int WIDTH = 800;
    
    /** The height of the game map */
    private static final int HEIGHT = 600;
    
    /** The x coordinate of the map's origin */
    private static final int ORIGIN_X = 0;
    
    /** The y coordinate of the map's origin */
    private static final int ORIGIN_Y = 0;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return a Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(ORIGIN_X, ORIGIN_Y, WIDTH, HEIGHT);
    }
}