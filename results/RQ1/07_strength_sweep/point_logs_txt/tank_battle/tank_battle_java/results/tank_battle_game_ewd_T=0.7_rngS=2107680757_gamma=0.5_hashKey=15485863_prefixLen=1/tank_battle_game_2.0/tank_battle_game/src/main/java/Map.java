/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * 
     * @return the width and height of the map
     */
    public int[] getBoundaries() {
        return new int[]{MAP_WIDTH, MAP_HEIGHT};
    }
}