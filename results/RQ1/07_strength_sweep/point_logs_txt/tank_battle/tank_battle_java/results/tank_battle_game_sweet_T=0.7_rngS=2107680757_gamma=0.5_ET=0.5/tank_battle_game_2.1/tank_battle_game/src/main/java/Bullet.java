/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement functionality.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet with given position.
     *
     * @param x the initial x coordinate of the bullet
     * @param y the initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This method updates the bullet's position based on its current direction.
     * For simplicity, we're moving the bullet upward.
     */
    public void move() {
        // Simple movement logic - move up
        y -= 10;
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