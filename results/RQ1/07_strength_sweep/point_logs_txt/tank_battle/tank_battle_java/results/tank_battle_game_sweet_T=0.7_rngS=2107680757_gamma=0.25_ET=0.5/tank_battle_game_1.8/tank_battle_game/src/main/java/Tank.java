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
    }

    /**
     * Moves the tank based on its current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // In a real implementation, this would handle input and movement logic
        // For now, we'll just simulate some movement
        this.x += SPEED;
        if (this.x > 800) { // Simple boundary check
            this.x = 0;
        }
    }

    /**
     * Fires a bullet from the tank.
     * This creates a new bullet at the tank's position.
     *
     * @return the newly created bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }

    /**
     * Gets the current x position of the tank.
     *
     * @return x position
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y position of the tank.
     *
     * @return y position
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Gets the width of the tank.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the tank.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
}