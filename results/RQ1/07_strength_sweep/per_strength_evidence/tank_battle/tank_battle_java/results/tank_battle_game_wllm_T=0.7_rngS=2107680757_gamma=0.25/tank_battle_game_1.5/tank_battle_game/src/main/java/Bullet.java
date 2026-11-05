/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 15;

    /**
     * Constructor to initialize a bullet at a given position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet forward.
     * This implementation moves the bullet in a fixed direction (upward).
     */
    public void move() {
        // Move bullet upward (negative y direction)
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Get the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the position of the bullet as a simple coordinate pair.
     * 
     * @return an array containing [x, y] coordinates
     */
    public int[] getPosition() {
        return new int[]{this.x, this.y};
    }
}