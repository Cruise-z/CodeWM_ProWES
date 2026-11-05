/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 5;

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
     * This is a simplified implementation that moves right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += MOVE_DISTANCE;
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