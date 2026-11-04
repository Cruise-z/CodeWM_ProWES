/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants
    private static final int MOVE_DISTANCE = 15;
    
    /**
     * Constructor to create a bullet at specified position.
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
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement - move right
        this.x += MOVE_DISTANCE;
    }
    
    /**
     * Get the x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}