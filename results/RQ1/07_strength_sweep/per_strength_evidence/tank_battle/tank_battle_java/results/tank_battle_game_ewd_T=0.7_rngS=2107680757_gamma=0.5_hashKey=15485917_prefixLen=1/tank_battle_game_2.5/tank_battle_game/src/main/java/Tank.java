/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing actions.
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
        this.x += SPEED;
        
        // Decrease fire cooldown if active
        if (this.fireCooldown > 0) {
            this.fireCooldown--;
        }
    }

    /**
     * Fires a bullet from the tank if cooldown allows.
     *
     * @return Bullet object if fired, otherwise null
     */
    public Bullet fire() {
        if (this.fireCooldown <= 0) {
            // Reset cooldown
            this.fireCooldown = FIRE_COOLDOWN;
            // Return a new bullet at the tank's position
            return new Bullet(this.x, this.y);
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
     * @param damage amount of damage taken
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}