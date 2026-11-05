/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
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
     * based on direction and speed.
     */
    public void move() {
        // For now, just increment the y position (moving upward)
        // In a real implementation, this would include proper movement logic
        this.y -= 10;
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