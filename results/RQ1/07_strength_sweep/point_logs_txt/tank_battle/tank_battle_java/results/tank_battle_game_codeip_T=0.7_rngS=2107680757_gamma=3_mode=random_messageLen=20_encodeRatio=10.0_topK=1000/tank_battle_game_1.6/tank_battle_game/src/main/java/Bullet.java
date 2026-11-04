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
     * In a real implementation, this would involve more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Gets the current x position of the bullet.
     * 
     * @return x position
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y position of the bullet.
     * 
     * @return y position
     */
    public int getY() {
        return this.y;
    }
}