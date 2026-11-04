/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet class.
     *
     * @param x initial x position of the bullet
     * @param y initial y position of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would include movement logic
     * and boundary checking.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        // and include boundary checking
        this.x += 10; // Move right by 10 units
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x position of the bullet.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y position of the bullet.
     *
     * @return y position
     */
    public int getY() {
        return y;
    }
}