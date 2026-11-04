/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    /**
     * Gets the boundaries of the map as a rectangle.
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
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isWithinBounds(int x, int y) {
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
    public boolean isBulletWithinBounds(Bullet bullet) {
        return isWithinBounds(bullet.getX(), bullet.getY());
    }
    
    /**
     * Checks if a tank is within the map boundaries.
     * 
     * @param tank the tank to check
     * @return true if the tank is within the map boundaries, false otherwise
     */
    public boolean isTankWithinBounds(Tank tank) {
        return isWithinBounds(tank.getX(), tank.getY());
    }
}