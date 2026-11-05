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
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would include movement logic and boundary checking.
     */
    public void move() {
        // Simple movement logic - move right by 15 units
        this.x += 15;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
}