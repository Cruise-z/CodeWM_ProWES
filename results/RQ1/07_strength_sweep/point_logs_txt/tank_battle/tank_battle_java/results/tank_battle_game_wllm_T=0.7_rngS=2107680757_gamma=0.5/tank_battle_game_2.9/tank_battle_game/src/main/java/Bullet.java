/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and positioning.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for the Bullet class.
     * Initializes the bullet with specified position.
     *
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a simplified movement implementation.
     */
    public void move() {
        // Simple movement logic - move upward
        y -= 10;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     *
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }
}