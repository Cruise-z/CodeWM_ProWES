/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;
    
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
     * Moves the tank to a new position.
     * In a real implementation, this would handle input and movement logic.
     */
    public void move() {
        // Simple movement logic - move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object or null if no bullet can be fired.
     *
     * @return Bullet object representing the fired bullet, or null if unsuccessful
     */
    public Bullet fire() {
        // In a more complex implementation, this would check if tank can fire
        // and handle cooldowns, etc.
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
    }
    
    /**
     * Gets the tank's current x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the tank's current y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the tank's width.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the tank's height.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the tank's current health.
     *
     * @return health points
     */
    public int getHealth() {
        return health;
    }
}