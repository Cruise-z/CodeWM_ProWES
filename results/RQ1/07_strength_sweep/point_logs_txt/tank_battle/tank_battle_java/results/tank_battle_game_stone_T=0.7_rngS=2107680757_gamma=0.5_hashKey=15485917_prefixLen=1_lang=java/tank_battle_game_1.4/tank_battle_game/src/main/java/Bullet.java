/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet at specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by updating its position.
     * In a real implementation, this would include more sophisticated movement logic.
     */
    public void move() {
        // Simple movement - move right by 1 unit
        this.x += 1;
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
}