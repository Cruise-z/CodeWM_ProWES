/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Default constructor for Bullet class.
     * Initializes bullet at position (0, 0).
     */
    public Bullet() {
        this.x = 0;
        this.y = 0;
    }
    
    /**
     * Constructor for Bullet class with specified initial position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a simple implementation that moves the bullet by 15 units in the positive x direction.
     */
    public void move() {
        // Simple movement logic - move 15 units in the positive x direction
        this.x += 15;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}