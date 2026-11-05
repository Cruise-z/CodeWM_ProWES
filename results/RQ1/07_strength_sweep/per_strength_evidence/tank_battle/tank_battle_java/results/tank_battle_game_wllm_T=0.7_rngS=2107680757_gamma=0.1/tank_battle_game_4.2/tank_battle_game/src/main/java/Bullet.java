/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement functionality.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor for the Bullet class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step in its current direction.
     * In a real implementation, this would consider direction and map boundaries.
     */
    public void move() {
        // Simple movement - move right
        this.x += MOVE_DISTANCE;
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