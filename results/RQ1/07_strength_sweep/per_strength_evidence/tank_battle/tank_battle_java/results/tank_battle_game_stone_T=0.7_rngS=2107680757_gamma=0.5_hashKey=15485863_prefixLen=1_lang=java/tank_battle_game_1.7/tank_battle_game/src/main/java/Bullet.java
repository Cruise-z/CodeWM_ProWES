/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet velocity
    private int velocityX;
    private int velocityY;
    
    // Bullet dimensions
    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet at specified position with default velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = 10; // Moving right by default
        this.velocityY = 0;  // No vertical movement
    }
    
    /**
     * Moves the bullet based on its velocity.
     * Updates the bullet's position for the next frame.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
    /**
     * Gets the bullet's x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the bullet's width.
     *
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the bullet's height.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}