/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;
    
    /**
     * Constructor for Tank class.
     * Initializes tank at specified position with full health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank based on its current direction.
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right, then down, then left, then up
        x += 5;
        if (x > 500) {
            x = 0;
            y += 5;
        }
        if (y > 400) {
            y = 0;
        }
    }
    
    /**
     * Fires a bullet from the tank.
     * Creates and returns a new bullet object.
     *
     * @return newly created bullet
     */
    public Bullet fire() {
        // Create bullet at tank's position
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }
    
    /**
     * Gets the tank's x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the tank's y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the tank's width.
     *
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the tank's height.
     *
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the tank's health.
     *
     * @return health
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the tank's health.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}