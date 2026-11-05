/**
 * Map class represents the game map boundaries.
 * It defines the playable area of the game.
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
     * @param x x coordinate to check
     * @param y y coordinate to check
     * @return true if point is within map boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return boundaries.contains(x, y);
    }
    
    /**
     * Check if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if bullet is within map boundaries, false otherwise
     */
    public boolean isBulletWithinBoundaries(Bullet bullet) {
        return isWithinBoundaries(bullet.getX(), bullet.getY());
    }
    
    /**
     * Check if a tank is within the map boundaries.
     * 
     * @param tank the tank to check
     * @return true if tank is within map boundaries, false otherwise
     */
    public boolean isTankWithinBoundaries(Tank tank) {
        return isWithinBoundaries(tank.getX(), tank.getY());
    }
}