/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet dimensions
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet at specified position.
     *
     * @param x initial x-coordinate of the bullet
     * @param y initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet forward.
     * In this simplified implementation, the bullet moves upward.
     */
    public void move() {
        // Simple movement: move upward
        y -= 10;
    }
    
    /**
     * Gets the x-coordinate of the bullet.
     *
     * @return x-coordinate of the bullet
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     *
     * @return y-coordinate of the bullet
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     *
     * @return width of the bullet
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     *
     * @return height of the bullet
     */
    public int getHeight() {
        return HEIGHT;
    }
}