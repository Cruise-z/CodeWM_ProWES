/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Get the boundaries of the map as a rectangle.
     * This method returns the dimensions of the game map.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
}