/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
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
     * Constructor initializes a tank at the specified position with default health.
     *
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = INITIAL_HEALTH;
    }

    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would respond to input commands.
     */
    public void move() {
        // For simplicity, move randomly
        this.x += (int)(Math.random() * SPEED * 2) - SPEED;
        this.y += (int)(Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return A new Bullet object or null if firing failed
     */
    public Bullet fire() {
        // For simplicity, always fire a bullet at current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return The x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return The y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return The health value
     */
    public int getHealth() {
        return this.health;
    }
}