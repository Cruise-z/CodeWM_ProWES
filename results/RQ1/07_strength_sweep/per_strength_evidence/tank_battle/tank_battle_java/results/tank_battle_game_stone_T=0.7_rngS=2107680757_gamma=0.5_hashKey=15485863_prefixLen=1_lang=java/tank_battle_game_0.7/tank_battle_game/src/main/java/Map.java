/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the valid playing area for game entities.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a given rectangle is completely within the map boundaries.
     * 
     * @param rect the rectangle to check
     * @return true if the rectangle is fully within boundaries, false otherwise
     */
    public boolean isRectangleInBounds(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(rect);
    }
}