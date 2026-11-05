/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x the initial x coordinate of the bullet
     * @param y the initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would contain more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move right by 1 unit
        x += 1;
    }
    
    // Getters for bullet properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}