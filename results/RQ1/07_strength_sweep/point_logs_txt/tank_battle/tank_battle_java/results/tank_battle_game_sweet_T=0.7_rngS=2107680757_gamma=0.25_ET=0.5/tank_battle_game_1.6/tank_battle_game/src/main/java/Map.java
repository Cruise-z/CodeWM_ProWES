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
     * Returns a rectangle representing the map's width and height.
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
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && 
               x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && 
               y <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if the bullet is within the map boundaries, false otherwise
     */
    public boolean isBulletInBounds(Bullet bullet) {
        return isInBounds(bullet.getX(), bullet.getY());
    }
    
    /**
     * Checks if a tank is within the map boundaries.
     * 
     * @param tank the tank to check
     * @return true if the tank is within the map boundaries, false otherwise
     */
    public boolean isTankInBounds(Tank tank) {
        return isInBounds(tank.getX(), tank.getY());
    }
}