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
     * This is a basic implementation that moves the bullet by 10 pixels in the x direction.
     * In a real game, this would be more sophisticated with velocity and direction.
     */
    public void move() {
        // Simple movement logic - move right by 10 pixels
        x += 10;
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