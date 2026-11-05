/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet.
     * Initializes bullet at given position.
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
     * In a real implementation, this would handle movement logic
     * including velocity and direction.
     */
    public void move() {
        // Simple movement - in a real game this would be more complex
        this.x += 15; // Move right by 15 units
        this.y += 15; // Move down by 15 units
    }
    
    // Getters for bullet properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}