/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet's position coordinates
    private int x;
    private int y;
    
    // Bullet's movement speed
    private static final int SPEED = 10;

    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step forward.
     * In this simplified implementation, we just move it right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += SPEED;
    }

    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
}