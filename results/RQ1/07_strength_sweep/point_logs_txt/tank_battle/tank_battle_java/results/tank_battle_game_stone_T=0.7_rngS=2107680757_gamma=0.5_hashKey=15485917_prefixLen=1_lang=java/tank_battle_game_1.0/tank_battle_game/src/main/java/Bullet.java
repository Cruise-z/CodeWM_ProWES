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
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a basic implementation that moves the bullet by 15 pixels upward.
     */
    public void move() {
        // Simple movement logic - move 15 pixels upward
        // In a real game, this would be more sophisticated with velocity and direction
        this.y -= 15;
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }
}