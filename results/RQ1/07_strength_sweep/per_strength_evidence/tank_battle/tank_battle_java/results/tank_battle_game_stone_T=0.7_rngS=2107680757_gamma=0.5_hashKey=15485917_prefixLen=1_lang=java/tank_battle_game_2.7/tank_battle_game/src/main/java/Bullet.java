/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int MOVE_DISTANCE = 15;

    /**
     * Constructor for the Bullet class.
     * Initializes a bullet at the specified position.
     *
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * This is a simplified implementation - in a full game this would handle
     * direction and velocity properly.
     */
    public void move() {
        // Simplified movement - move right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Gets the current x-coordinate of the bullet.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the bullet.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
}