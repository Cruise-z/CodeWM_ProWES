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
     * Initializes bullet with default position.
     */
    public Bullet() {
        this.x = 0;
        this.y = 0;
    }
    
    /**
     * Constructor for Bullet class with specified position.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by one unit in the current direction.
     * This is a simplified implementation for demonstration.
     */
    public void move() {
        // Move bullet one unit to the right for demonstration
        this.x += 1;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}