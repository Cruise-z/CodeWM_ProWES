/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * In this simplified implementation, it moves right.
     */
    public void move() {
        this.x += SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}