/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default tank size
    private static final int TANK_WIDTH = 40;
    private static final int TANK_HEIGHT = 40;

    /**
     * Constructor initializes a tank at the specified position with full health.
     * 
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }

    /**
     * Moves the tank one step in its current direction.
     * In a simplified implementation, this moves the tank right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += 5;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        // For simplicity, bullets are fired to the right
        return new Bullet(this.x + TANK_WIDTH, this.y + TANK_HEIGHT / 2);
    }

    /**
     * Gets the x-coordinate of the tank.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the tank.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     * 
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Gets the width of the tank.
     * 
     * @return the tank width
     */
    public int getWidth() {
        return TANK_WIDTH;
    }

    /**
     * Gets the height of the tank.
     * 
     * @return the tank height
     */
    public int getHeight() {
        return TANK_HEIGHT;
    }
}