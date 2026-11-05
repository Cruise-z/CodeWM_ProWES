/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;

    /**
     * Constructor for Bullet.
     * Initializes bullet at given position.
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
     * In a real implementation, this would move in the direction the bullet was fired.
     */
    public void move() {
        // Simple movement - move upward (negative y direction)
        y -= SPEED;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}