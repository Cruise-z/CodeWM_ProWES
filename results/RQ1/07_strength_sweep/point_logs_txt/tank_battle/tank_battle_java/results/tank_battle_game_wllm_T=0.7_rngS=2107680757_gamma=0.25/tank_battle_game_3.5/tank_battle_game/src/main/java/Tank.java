/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor initializes a tank at the specified position with default health.
     *
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation - in a real game this would involve
     * input handling and more complex movement logic.
     */
    public void move() {
        // Simple movement logic - moves right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * This method creates and returns a new bullet instance.
     *
     * @return A new Bullet instance fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Reduces the tank's health when hit.
     *
     * @param damage Amount of damage to apply
     */
    public void reduceHealth(int damage) {
        this.health -= damage;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return Current health value
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
}