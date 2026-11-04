/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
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
     * Move the tank based on its current direction.
     * This method updates the tank's position.
     */
    public void move() {
        // Example movement logic - can be extended to support direction control
        this.x += SPEED;
        this.y += SPEED;
    }

    /**
     * Fire a bullet from the tank.
     * This method creates and returns a new bullet instance.
     *
     * @return Bullet instance representing the fired bullet
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }

    /**
     * Get the tank's x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the tank's y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the tank's health.
     *
     * @return health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Set the tank's health.
     *
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Get the tank's width.
     *
     * @return tank width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Get the tank's height.
     *
     * @return tank height
     */
    public int getHeight() {
        return HEIGHT;
    }
}