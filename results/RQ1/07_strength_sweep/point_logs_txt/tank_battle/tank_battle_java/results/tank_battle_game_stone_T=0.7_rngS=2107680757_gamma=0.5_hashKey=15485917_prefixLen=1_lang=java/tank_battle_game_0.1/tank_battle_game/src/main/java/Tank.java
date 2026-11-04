/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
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
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = INITIAL_HEALTH;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Move tank by speed amount
        this.x += SPEED;
        
        // Simple boundary check - wrap around screen
        if (this.x > 800) {
            this.x = 0;
        }
    }

    /**
     * Fires a bullet from the tank.
     * The bullet is created at the tank's current position.
     *
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Reduces the tank's health when it takes damage.
     *
     * @param damage amount of damage to apply
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Gets the current health of the tank.
     *
     * @return current health value
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}