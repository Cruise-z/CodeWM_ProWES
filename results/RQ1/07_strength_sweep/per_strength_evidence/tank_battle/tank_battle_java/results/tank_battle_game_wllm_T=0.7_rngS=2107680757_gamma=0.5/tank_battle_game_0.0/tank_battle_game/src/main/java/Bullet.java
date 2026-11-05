/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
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
     * Moves the bullet to a new position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        this.x += 10;
    }
    
    // Getters and setters for bullet properties
    
    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Sets the x coordinate of the bullet.
     *
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Sets the y coordinate of the bullet.
     *
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}