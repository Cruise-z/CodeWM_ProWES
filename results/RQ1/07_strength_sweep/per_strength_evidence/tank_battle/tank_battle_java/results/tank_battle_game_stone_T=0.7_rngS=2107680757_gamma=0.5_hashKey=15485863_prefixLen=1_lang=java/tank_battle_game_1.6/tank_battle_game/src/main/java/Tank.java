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
     * Moves the tank in the game world.
     * This is a placeholder implementation that moves the tank right.
     */
    public void move() {
        // Simple movement logic - move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Creates and returns a new bullet at the tank's current position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create bullet at tank's position
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }
    
    // Getters for tank properties
    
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
     * Gets the health of the tank.
     *
     * @return health of the tank
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health of the tank.
     *
     * @param health new health value for the tank
     */
    public void setHealth(int health) {
        this.health = health;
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
}