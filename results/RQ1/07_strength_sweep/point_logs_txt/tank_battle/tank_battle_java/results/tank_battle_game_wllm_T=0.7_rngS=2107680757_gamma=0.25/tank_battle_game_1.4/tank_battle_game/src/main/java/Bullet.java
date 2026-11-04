/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 15;

    /**
     * Constructor initializes a bullet with given position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet one step in its current direction.
     * This is a simplified implementation - in a real game this would involve 
     * more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move upward (negative y direction)
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Get the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}