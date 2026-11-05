/**
 * Map class represents the game map boundaries.
 * This class provides information about the map dimensions and boundaries.
 */
public class Map {
    // Map dimensions
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int BORDER_SIZE = 10;

    /**
     * Gets the boundaries of the map as a rectangle.
     * The boundaries define the playable area of the game.
     *
     * @return Rectangle representing the map boundaries
     */
    public Rectangle getBoundaries() {
        return new Rectangle(BORDER_SIZE, BORDER_SIZE, WIDTH - 2 * BORDER_SIZE, HEIGHT - 2 * BORDER_SIZE);
    }

    /**
     * Checks if a point is within the map boundaries.
     *
     * @param x x-coordinate to check
     * @param y y-coordinate to check
     * @return true if point is within boundaries, false otherwise
     */
    public boolean isInBounds(int x, int y) {
        Rectangle boundaries = getBoundaries();
        return x >= boundaries.x && x <= boundaries.x + boundaries.width &&
               y >= boundaries.y && y <= boundaries.y + boundaries.height;
    }

    /**
     * Checks if a bullet is still within the map boundaries.
     *
     * @param bullet the bullet to check
     * @return true if bullet is within boundaries, false otherwise
     */
    public boolean isBulletInBounds(Bullet bullet) {
        return isInBounds(bullet.getX(), bullet.getY());
    }

    /**
     * Inner class representing a rectangle with x, y, width, and height.
     */
    public static class Rectangle {
        public final int x;
        public final int y;
        public final int width;
        public final int height;

        public Rectangle(int x, int y, int width, int height) {
            this.x = x;
            this.y = y;
            this.width = width;
            this.height = height;
        }
    }
}