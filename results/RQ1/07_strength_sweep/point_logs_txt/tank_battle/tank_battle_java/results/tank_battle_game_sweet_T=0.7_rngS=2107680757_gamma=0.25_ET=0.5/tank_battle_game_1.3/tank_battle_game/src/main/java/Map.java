/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map.
     * Returns a rectangle representing the map's boundaries.
     *
     * @return a Rectangle object representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if the bullet is within the map boundaries, false otherwise
     */
    public boolean isBulletWithinBoundaries(Bullet bullet) {
        return isWithinBoundaries(bullet.getX(), bullet.getY());
    }
    
    /**
     * Checks if a tank is within the map boundaries.
     * 
     * @param tank the tank to check
     * @return true if the tank is within the map boundaries, false otherwise
     */
    public boolean isTankWithinBoundaries(Tank tank) {
        return isWithinBoundaries(tank.getX(), tank.getY());
    }
}