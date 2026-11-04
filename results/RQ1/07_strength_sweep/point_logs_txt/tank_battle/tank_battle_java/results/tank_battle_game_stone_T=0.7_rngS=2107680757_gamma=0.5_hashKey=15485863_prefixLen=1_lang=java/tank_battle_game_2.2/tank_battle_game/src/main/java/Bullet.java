/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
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
     * Initializes bullet position and velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = 5;  // Default horizontal velocity
        this.velocityY = 0;  // Default vertical velocity
    }
    
    /**
     * Moves the bullet based on its velocity.
     * Updates the bullet's position.
     */
    public void move() {
        this.x += this.velocityX;
        this.y += this.velocityY;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     *
     * @return bullet width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     *
     * @return bullet height
     */
    public int getHeight() {
        return HEIGHT;
    }
}