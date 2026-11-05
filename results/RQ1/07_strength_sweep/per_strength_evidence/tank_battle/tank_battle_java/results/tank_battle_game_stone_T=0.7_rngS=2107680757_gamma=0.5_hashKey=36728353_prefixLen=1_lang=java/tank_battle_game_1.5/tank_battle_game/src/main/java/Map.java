/**
 * Map class represents the game map boundaries.
 * This class provides information about the map's dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int MAP_WIDTH = 800;
    private static final int MAP_HEIGHT = 600;
    
    // Map boundaries represented as a rectangle
    private final Rectangle boundaries;

    /**
     * Constructor initializes the map boundaries.
     */
    public Map() {
        this.boundaries = new Rectangle(0, 0, MAP_WIDTH, MAP_HEIGHT);
    }

    /**
     * Gets the boundaries of the map.
     * 
     * @return the map boundaries as a Rectangle
     */
    public Rectangle getBoundaries() {
        return this.boundaries;
    }
    
    /**
     * Checks if a point is within the map boundaries.
     * 
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isWithinBoundaries(int x, int y) {
        return boundaries.contains(x, y);
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @return true if the bullet is within boundaries, false otherwise
     */
    public boolean isBulletWithinBoundaries(Bullet bullet) {
        return isWithinBoundaries(bullet.getX(), bullet.getY());
    }
    
    /**
     * Checks if a tank is within the map boundaries.
     * 
     * @param tank the tank to check
     * @return true if the tank is within boundaries, false otherwise
     */
    public boolean isTankWithinBoundaries(Tank tank) {
        return isWithinBoundaries(tank.getX(), tank.getY());
    }
}