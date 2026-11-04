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
     * @param x initial x-coordinate of the tank
     * @param y initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank in the current direction.
     * This is a placeholder implementation - actual movement logic would be more complex.
     */
    public void move() {
        // Simple movement logic - moves right by 5 units each time
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object representing the fired bullet, or null if no bullet was fired
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
    }
    
    /**
     * Gets the x-coordinate of the tank.
     *
     * @return x-coordinate of the tank
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the tank.
     *
     * @return y-coordinate of the tank
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     *
     * @return width of the tank
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     *
     * @return height of the tank
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the health of the tank.
     *
     * @return health of the tank
     */
    public int getHealth() {
        return health;
    }
}