/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet speed
    private static final int SPEED = 5;
    
    // Bullet dimensions
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor to create a bullet at specified position.
     * 
     * @param x X coordinate of the bullet's position
     * @param y Y coordinate of the bullet's position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet forward based on its current direction.
     * In a simplified implementation, this moves the bullet upward.
     */
    public void move() {
        // Simple upward movement for demonstration
        // In a real game, this would be controlled by direction
        this.y -= SPEED;
    }
    
    /**
     * Gets the X coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return Width value
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return Height value
     */
    public int getHeight() {
        return HEIGHT;
    }
}