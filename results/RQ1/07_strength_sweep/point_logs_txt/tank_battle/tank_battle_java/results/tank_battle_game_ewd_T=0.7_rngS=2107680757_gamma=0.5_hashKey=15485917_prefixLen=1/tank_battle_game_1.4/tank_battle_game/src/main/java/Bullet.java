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
     * Moves the bullet by a fixed amount in the current direction.
     * This is a simplified implementation - in a real game this would
     * likely involve more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 10 units each time
        this.x += 10;
    }
    
    // Getters
    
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