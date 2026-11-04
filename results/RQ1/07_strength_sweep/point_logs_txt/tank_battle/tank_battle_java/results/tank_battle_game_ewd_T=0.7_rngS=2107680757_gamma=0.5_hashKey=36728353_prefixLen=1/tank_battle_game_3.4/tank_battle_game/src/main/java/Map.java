/**
 * Map class represents the game map with boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    /** The width of the map */
    private static final int MAP_WIDTH = 800;
    
    /** The height of the map */
    private static final int MAP_HEIGHT = 600;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}