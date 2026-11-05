/**
 * Map class represents the game map boundaries.
 * This class defines the playable area of the game.
 */
public class Map {
    // Map boundaries
    private int width;
    private int height;
    private static final int DEFAULT_WIDTH = 800;
    private static final int DEFAULT_HEIGHT = 600;

    /**
     * Constructor for the Map class.
     * Initializes the map with default dimensions.
     */
    public Map() {
        this.width = DEFAULT_WIDTH;
        this.height = DEFAULT_HEIGHT;
    }

    /**
     * Constructor for the Map class with custom dimensions.
     *
     * @param width  the width of the map
     * @param height the height of the map
     */
    public Map(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Gets the width of the map.
     *
     * @return the width of the map
     */
    public int getWidth() {
        return this.width;
    }

    /**
     * Gets the height of the map.
     *
     * @return the height of the map
     */
    public int getHeight() {
        return this.height;
    }

    /**
     * Checks if a given point is within the map boundaries.
     *
     * @param x the x coordinate to check
     * @param y the y coordinate to check
     * @return true if the point is within the map boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        return x >= 0 && x <= this.width && y >= 0 && y <= this.height;
    }

    /**
     * Checks if a bullet is within the map boundaries.
     * This method can be used to determine if a bullet should be removed
     * when it goes out of bounds.
     *
     * @param bullet the bullet to check
     * @return true if the bullet is within the map boundaries, false otherwise
     */
    public boolean isBulletInBounds(Bullet bullet) {
        return isInBounds(bullet.getX(), bullet.getY());
    }

    /**
     * Checks if a tank is within the map boundaries.
     * This method can be used to prevent tanks from moving outside the map.
     *
     * @param tank the tank to check
     * @return true if the tank is within the map boundaries, false otherwise
     */
    public boolean isTankInBounds(Tank tank) {
        return isInBounds(tank.getX(), tank.getY());
    }
}