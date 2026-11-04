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
     * This is a placeholder implementation that moves the tank right.
     */
    public void move() {
        // Simple movement logic - move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return Bullet object or null if unable to fire
     */
    public Bullet fire() {
        // Simple firing logic - create bullet at tank's position
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
    }
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the health of the tank.
     *
     * @return tank health
     */
    public int getHealth() {
        return health;
    }
}