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
     * Constructor initializes a bullet at the specified position.
     * 
     * @param x The initial x coordinate of the bullet
     * @param y The initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward in its current direction.
     * In this simplified implementation, bullets move upward.
     */
    public void move() {
        // Move bullet upward (positive y direction)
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