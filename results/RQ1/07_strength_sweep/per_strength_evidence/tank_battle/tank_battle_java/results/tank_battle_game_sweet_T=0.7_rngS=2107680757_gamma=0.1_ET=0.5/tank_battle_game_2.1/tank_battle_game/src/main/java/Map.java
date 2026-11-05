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
     * This method returns the dimensions of the game map.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet bullet to check
     * @return true if bullet is within map boundaries, false otherwise
     */
    public boolean isBulletWithinBounds(Bullet bullet) {
        if (bullet == null) {
            return false;
        }
        return isWithinBounds(bullet.getX(), bullet.getY());
    }
    
    /**
     * Checks if a tank is within the map boundaries.
     * 
     * @param tank tank to check
     * @return true if tank is within map boundaries, false otherwise
     */
    public boolean isTankWithinBounds(Tank tank) {
        if (tank == null) {
            return false;
        }
        return isWithinBounds(tank.getX(), tank.getY());
    }
}