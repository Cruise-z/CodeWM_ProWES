/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int INITIAL_HEALTH = 100;
    
    /**
     * Constructor for the Tank class.
     * Initializes a tank at the specified position with full health.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = INITIAL_HEALTH;
    }
    
    /**
     * Moves the tank based on its current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // In a more complex implementation, this would handle actual movement logic
        // For now, we'll just simulate movement by changing position
        this.x += SPEED;
        this.y += SPEED;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, otherwise returns null.
     *
     * @return a new Bullet object or null if firing fails
     */
    public Bullet fire() {
        // In a more complex implementation, this would create a bullet
        // with appropriate trajectory and position based on tank's direction
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return this.health;
    }
}