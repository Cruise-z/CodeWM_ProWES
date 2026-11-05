/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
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
     * Moves the bullet forward.
     * In a simplified implementation, this moves the bullet right.
     */
    public void move() {
        // Simplified movement - move right
        this.x += SPEED;
    }

    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
}