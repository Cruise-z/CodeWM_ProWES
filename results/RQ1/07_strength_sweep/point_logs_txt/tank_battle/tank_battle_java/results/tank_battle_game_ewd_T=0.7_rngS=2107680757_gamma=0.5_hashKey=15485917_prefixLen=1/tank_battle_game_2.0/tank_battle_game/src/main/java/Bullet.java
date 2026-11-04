/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;

    /**
     * Constructor for the Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward based on its current trajectory.
     * In this simplified implementation, the bullet moves right.
     */
    public void move() {
        // Simple movement logic - move right
        x += SPEED;
    }

    /**
     * Gets the current x position of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
}