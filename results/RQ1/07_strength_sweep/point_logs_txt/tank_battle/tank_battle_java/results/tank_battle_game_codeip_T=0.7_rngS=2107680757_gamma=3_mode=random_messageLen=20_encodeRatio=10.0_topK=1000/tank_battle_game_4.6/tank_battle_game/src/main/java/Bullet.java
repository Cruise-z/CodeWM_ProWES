/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet configuration
    private static final int SPEED = 10;

    /**
     * Constructor for Bullet class.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward.
     * In a real implementation, this would handle direction and boundary checks.
     */
    public void move() {
        // Simple movement - in a real game this would be more sophisticated
        // with direction handling and boundary checks
        this.y -= SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
}