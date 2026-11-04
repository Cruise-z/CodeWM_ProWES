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
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Move the tank in the current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // For simplicity, we're just moving the tank right
        this.x += SPEED;
    }

    /**
     * Fire a bullet from the tank.
     * Returns a new bullet if successful, otherwise returns null.
     *
     * @return Bullet object or null if firing fails
     */
    public Bullet fire() {
        // Simple implementation - fire bullet to the right
        return new Bullet(this.x + 10, this.y + 5);
    }

    // Getters for tank properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    /**
     * Reduce tank health when hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Check if tank is still alive.
     *
     * @return true if tank has health greater than 0, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }
}