/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor to initialize a bullet with given position.
     * 
     * @param x initial x-coordinate of the bullet
     * @param y initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by updating its position.
     * In a real implementation, this would include more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 1 unit
        x += 1;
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