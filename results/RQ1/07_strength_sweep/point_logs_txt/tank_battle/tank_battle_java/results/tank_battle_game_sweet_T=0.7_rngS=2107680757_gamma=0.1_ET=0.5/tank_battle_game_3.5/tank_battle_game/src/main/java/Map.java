/**
 * Map class represents the game map boundaries.
 * This class provides information about the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    private static final int MAP_X = 0;
    private static final int MAP_Y = 0;

    /**
     * Gets the boundaries of the game map.
     * Returns a Rectangle object representing the map's dimensions and position.
     *
     * @return Rectangle representing the map boundaries
     */
    public java.awt.Rectangle getBoundaries() {
        return new java.awt.Rectangle(MAP_X, MAP_Y, MAP_WIDTH, MAP_HEIGHT);
    }
}