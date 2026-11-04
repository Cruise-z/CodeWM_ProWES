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
     * 
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would handle movement logic
     * based on velocity or direction.
     */
    public void move() {
        // Simple movement logic - move upward
        y -= 10;
    }
    
    /**
     * Gets the current x position of the bullet.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y position of the bullet.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }
}