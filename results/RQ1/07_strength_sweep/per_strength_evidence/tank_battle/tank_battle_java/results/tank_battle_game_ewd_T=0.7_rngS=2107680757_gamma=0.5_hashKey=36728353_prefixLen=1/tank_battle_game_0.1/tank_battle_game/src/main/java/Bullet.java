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
        this(0, 0);
    }
    
    /**
     * Constructor for Bullet class with specified initial position.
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
        // Simple movement logic - in a real game this would be more complex
        x += 2; // Move right by 2 units
        y += 2; // Move down by 2 units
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