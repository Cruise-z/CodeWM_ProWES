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
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a basic implementation that moves the bullet upwards by 10 pixels.
     * In a real game, this would be more sophisticated with velocity and direction.
     */
    public void move() {
        // Simple movement logic - move up by 10 pixels
        y -= 10;
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
}