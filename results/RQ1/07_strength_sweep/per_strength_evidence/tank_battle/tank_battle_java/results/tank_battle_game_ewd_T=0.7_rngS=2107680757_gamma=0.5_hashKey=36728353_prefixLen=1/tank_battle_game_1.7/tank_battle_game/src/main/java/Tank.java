/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int SPEED = 5;
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor to initialize a tank at a given position.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would include direction and boundary checking.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * Returns null if no bullet can be fired (e.g., cooldown or ammo).
     *
     * @return a Bullet object if fired, otherwise null
     */
    public Bullet fire() {
        // Simple firing logic - creates a bullet in front of the tank
        return new Bullet(this.x + 20, this.y + 10);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return the y coordinate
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