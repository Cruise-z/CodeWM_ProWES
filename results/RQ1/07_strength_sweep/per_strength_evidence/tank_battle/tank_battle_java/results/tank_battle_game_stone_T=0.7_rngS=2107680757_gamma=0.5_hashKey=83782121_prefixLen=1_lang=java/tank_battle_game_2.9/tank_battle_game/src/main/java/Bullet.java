/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and destruction logic.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private boolean destroyed;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet at the specified position.
     * 
     * @param x The initial x-coordinate of the bullet
     * @param y The initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.destroyed = false;
    }

    /**
     * Moves the bullet forward based on its current direction.
     * In this simple implementation, bullets move to the right.
     */
    public void move() {
        // Move bullet to the right
        this.x += SPEED;
    }

    // Getters for bullet properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /**
     * Marks the bullet as destroyed.
     */
    public void destroy() {
        this.destroyed = true;
    }

    /**
     * Checks if the bullet has been destroyed.
     * 
     * @return true if the bullet is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return destroyed;
    }
}