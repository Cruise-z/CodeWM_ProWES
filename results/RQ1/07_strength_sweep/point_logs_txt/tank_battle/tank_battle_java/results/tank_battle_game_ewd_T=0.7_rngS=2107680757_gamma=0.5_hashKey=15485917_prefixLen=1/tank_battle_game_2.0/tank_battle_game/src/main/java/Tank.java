/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int FIRE_COOLDOWN = 10;
    private int fireCooldown;

    /**
     * Constructor for the Tank class.
     *
     * @param x initial x position
     * @param y initial y position
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
        this.fireCooldown = 0;
    }

    /**
     * Moves the tank based on its current direction.
     * In this simplified implementation, the tank moves right.
     */
    public void move() {
        // Simple movement logic - move right
        x += SPEED;
        
        // Decrease fire cooldown if active
        if (fireCooldown > 0) {
            fireCooldown--;
        }
    }

    /**
     * Fires a bullet from the tank if cooldown allows.
     *
     * @return Bullet object if fired, otherwise null
     */
    public Bullet fire() {
        if (fireCooldown <= 0) {
            // Reset cooldown
            fireCooldown = FIRE_COOLDOWN;
            // Return new bullet at tank's position
            return new Bullet(x, y);
        }
        return null;
    }

    /**
     * Gets the current x position of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return health;
    }

    /**
     * Reduces the tank's health when hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        health -= damage;
        if (health < 0) {
            health = 0;
        }
    }
}