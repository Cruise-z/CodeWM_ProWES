/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement logic.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet.
     * Initializes the bullet with given position.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In this simplified implementation, the bullet moves upward.
     */
    public void move() {
        // Simple movement logic - move upward
        this.y -= 10;
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}