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
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }
    
    /**
     * Check if a point is within the map boundaries.
     * 
     * @param x The x coordinate to check
     * @param y The y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Check if a bullet is within the map boundaries.
     * 
     * @param bullet The bullet to check
     * @return true if the bullet is within the map boundaries, false otherwise
     */
    public boolean isBulletWithinBounds(Bullet bullet) {
        return isWithinBounds(bullet.getX(), bullet.getY());
    }
    
    /**
     * Check if a tank is within the map boundaries.
     * 
     * @param tank The tank to check
     * @return true if the tank is within the map boundaries, false otherwise
     */
    public boolean isTankWithinBounds(Tank tank) {
        return isWithinBounds(tank.getX(), tank.getY());
    }
}