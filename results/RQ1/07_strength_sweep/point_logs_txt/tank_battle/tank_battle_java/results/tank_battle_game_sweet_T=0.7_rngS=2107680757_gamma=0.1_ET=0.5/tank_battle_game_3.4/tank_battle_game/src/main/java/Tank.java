/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;

    /**
     * Constructor initializes a tank with specified position and health.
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
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right, then down, then left, then up
        // This is just a placeholder for actual movement logic
        x += SPEED;
        
        // Reset position if tank goes off screen
        if (x > 800) {
            x = 0;
            y += HEIGHT;
        }
    }

    /**
     * Fires a bullet from the tank's position.
     * This is a simplified implementation that creates a bullet at the tank's position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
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
     * Gets the current y coordinate of the tank.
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
     * Reduces the tank's health when it gets hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        health -= damage;
    }

    /**
     * Checks if the tank is still alive.
     *
     * @return true if health is greater than 0, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
    }
}