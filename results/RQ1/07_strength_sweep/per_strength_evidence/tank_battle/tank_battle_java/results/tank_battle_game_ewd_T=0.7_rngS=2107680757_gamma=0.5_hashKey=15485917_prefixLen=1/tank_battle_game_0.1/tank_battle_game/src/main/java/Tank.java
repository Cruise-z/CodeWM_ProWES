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
    private static final int DAMAGE = 10;

    /**
     * Constructor initializes a tank with given position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank based on its current direction.
     * In a simplified implementation, moves right.
     */
    public void move() {
        // Simplified movement - move right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return Bullet object representing the fired bullet, or null if no bullet can be fired
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x, this.y, DAMAGE);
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
     * Reduces tank's health when hit by a bullet.
     *
     * @param damage amount of damage to apply
     */
    public void takeDamage(int damage) {
        this.health -= damage;
    }
}