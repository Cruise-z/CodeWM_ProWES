/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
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
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward based on its current direction.
     * In this simplified implementation, bullets move upward.
     */
    public void move() {
        // Simple movement logic - move upward
        y -= SPEED;
    }

    // Getter methods for testing purposes
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }
}