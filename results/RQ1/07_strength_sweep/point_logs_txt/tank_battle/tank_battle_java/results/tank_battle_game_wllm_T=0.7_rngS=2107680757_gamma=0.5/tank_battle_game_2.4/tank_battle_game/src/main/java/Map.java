/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries represented as a rectangle
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;
    private static final int DEFAULT_X = 0;
    private static final int DEFAULT_Y = 0;

    // Map dimensions
    private final int width;
    private final int height;
    private final int x;
    private final int y;

    /**
     * Default constructor for Map class.
     * Initializes map with default boundaries.
     */
    public Map() {
        this(DEFAULT_X, DEFAULT_Y, DEFAULT_WIDTH, DEFAULT_HEIGHT);
    }

    /**
     * Constructor for Map class with custom boundaries.
     * 
     * @param x      X coordinate of the map origin
     * @param y      Y coordinate of the map origin
     * @param width  Width of the map
     * @param height Height of the map
     */
    public Map(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the boundaries of the map as a rectangle.
     * 
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(x, y, width, height);
    }

    /**
     * Checks if a given point is within the map boundaries.
     * 
     * @param x X coordinate to check
     * @param y Y coordinate to check
     * @return true if the point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= this.x && x <= (this.x + this.width) && 
               y >= this.y && y <= (this.y + this.height);
    }

    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet Bullet to check
     * @return true if the bullet is within boundaries, false otherwise
     */
    public boolean isBulletInBounds(Bullet bullet) {
        if (bullet == null) {
            return false;
        }
        return isInBounds(bullet.getX(), bullet.getY());
    }

    /**
     * Checks if a tank is within the map boundaries.
     * 
     * @param tank Tank to check
     * @return true if the tank is within boundaries, false otherwise
     */
    public boolean isTankInBounds(Tank tank) {
        if (tank == null) {
            return false;
        }
        return isInBounds(tank.getX(), tank.getY());
    }
}