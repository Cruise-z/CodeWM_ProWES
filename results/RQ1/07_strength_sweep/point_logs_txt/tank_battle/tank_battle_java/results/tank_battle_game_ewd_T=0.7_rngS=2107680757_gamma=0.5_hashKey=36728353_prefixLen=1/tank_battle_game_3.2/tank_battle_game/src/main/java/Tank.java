/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    /** The health of the tank */
    private int health;
    
    /** The x coordinate of the tank's position */
    private int x;
    
    /** The y coordinate of the tank's position */
    private int y;
    
    /** The width of the tank */
    private static final int WIDTH = 50;
    
    /** The height of the tank */
    private static final int HEIGHT = 50;
    
    /** The speed at which the tank moves */
    private static final int SPEED = 5;

    /**
     * Constructor for the Tank class.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.health = 100;
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation that moves the tank
     * in a fixed pattern for demonstration purposes.
     */
    public void move() {
        // Simple movement logic - move right then down
        if (x < 750) {
            x += SPEED;
        } else if (y < 550) {
            y += SPEED;
        } else {
            // Reset position when reaching end
            x = 100;
            y = 100;
        }
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return a Bullet object or null if the tank cannot fire
     */
    public Bullet fire() {
        // Simplified firing logic - always fire a bullet
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }

    /**
     * Gets the current health of the tank.
     *
     * @return the tank's health
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the tank.
     *
     * @return the width
     */
    public static int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the tank.
     *
     * @return the height
     */
    public static int getHeight() {
        return HEIGHT;
    }
}