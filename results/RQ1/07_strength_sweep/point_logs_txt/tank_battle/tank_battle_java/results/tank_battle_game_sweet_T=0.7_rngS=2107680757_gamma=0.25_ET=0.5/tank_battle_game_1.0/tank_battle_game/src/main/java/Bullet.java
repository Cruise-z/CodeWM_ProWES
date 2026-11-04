/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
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
     * Moves the bullet forward.
     * In a real implementation, this would consider direction.
     * For simplicity, we'll just move it right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += SPEED;
    }

    /**
     * Gets the current x position of the bullet.
     *
     * @return x position
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y position of the bullet.
     *
     * @return y position
     */
    public int getY() {
        return this.y;
    }
}