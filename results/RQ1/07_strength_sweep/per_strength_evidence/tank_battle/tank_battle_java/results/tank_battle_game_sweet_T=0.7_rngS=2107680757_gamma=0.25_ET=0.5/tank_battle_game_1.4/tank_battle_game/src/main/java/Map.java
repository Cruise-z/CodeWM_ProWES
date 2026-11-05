/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    private static final int BORDER_SIZE = 10;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(BORDER_SIZE, BORDER_SIZE, 
                           MAP_WIDTH - 2 * BORDER_SIZE, 
                           MAP_HEIGHT - 2 * BORDER_SIZE);
    }

    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }

    /**
     * Checks if a rectangle is within the map boundaries.
     *
     * @param rect rectangle to check
     * @return true if rectangle is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(Rectangle rect) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(rect);
    }
}