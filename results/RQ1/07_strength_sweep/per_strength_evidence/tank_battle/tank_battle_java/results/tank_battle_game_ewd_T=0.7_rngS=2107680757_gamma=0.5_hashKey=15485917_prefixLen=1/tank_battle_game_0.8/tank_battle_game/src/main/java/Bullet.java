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
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor to initialize a bullet with given position and velocity.
     *
     * @param x the initial x coordinate of the bullet
     * @param y the initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = 10; // Default horizontal velocity
        this.velocityY = 0;  // Default vertical velocity
    }
    
    /**
     * Moves the bullet by updating its position based on velocity.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }
    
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
    
    /**
     * Gets the width of the bullet.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}