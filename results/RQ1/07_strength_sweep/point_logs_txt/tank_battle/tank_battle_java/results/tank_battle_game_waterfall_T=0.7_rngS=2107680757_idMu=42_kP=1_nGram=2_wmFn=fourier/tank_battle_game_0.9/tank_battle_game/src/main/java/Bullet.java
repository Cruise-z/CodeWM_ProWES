/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor to initialize a bullet with specified position.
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
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}