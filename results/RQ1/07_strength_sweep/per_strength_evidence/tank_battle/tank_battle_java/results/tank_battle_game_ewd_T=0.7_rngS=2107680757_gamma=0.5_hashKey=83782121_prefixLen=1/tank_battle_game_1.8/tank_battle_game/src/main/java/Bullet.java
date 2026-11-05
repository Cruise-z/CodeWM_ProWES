/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int SIZE = 5;

    /**
     * Constructor initializes a bullet with given position.
     *
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     * @param speed Initial speed of the bullet
     */
    public Bullet(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        // Note: Speed parameter is included for potential future extensions
        // Currently using a constant speed defined in the class
    }

    /**
     * Moves the bullet forward based on its current direction.
     * In a real implementation, this would move in the direction the tank is facing.
     */
    public void move() {
        // For simplicity, we'll move the bullet upward (in typical game coordinate system)
        // In a full implementation, this would consider bullet direction
        y -= SPEED;
    }

    /**
     * Gets the x-coordinate of the bullet.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the bullet.
     *
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the size of the bullet.
     *
     * @return size of the bullet
     */
    public int getSize() {
        return SIZE;
    }
}