/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int MAX_HEALTH = 100;
    private static final int MOVE_SPEED = 5;

    /**
     * Constructor initializes a tank at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank in the current direction.
     * In a real implementation, this would respond to input.
     */
    public void move() {
        // For this exercise, we'll just move the tank in a fixed pattern
        // In a real game, this would be controlled by input
        x += MOVE_SPEED;
        y += MOVE_SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(x, y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Sets the x coordinate of the tank.
     *
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y coordinate of the tank.
     *
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }

    /**
     * Checks if the tank is alive (has health greater than 0).
     *
     * @return true if tank is alive, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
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

    /**
     * Gets the current health of the tank.
     *
     * @return current health value
     */
    public int getHealth() {
        return health;
    }
}