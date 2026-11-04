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
     * In a real implementation, this would consider tank direction and movement logic.
     */
    public void move() {
        // Simple movement logic - moves tank right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this would consider tank's direction
        // and create a bullet at the tank's position
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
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
}