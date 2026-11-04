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
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a simplified implementation that moves the bullet upward by 10 units.
     */
    public void move() {
        // Simplified movement logic - move upward by 10 units
        y -= 10;
    }
    
    // Getters for bullet properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}