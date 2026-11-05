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
    
    /** The speed at which the tank moves */
    private static final int SPEED = 5;
    
    /** The size of the tank */
    private static final int SIZE = 30;

    /**
     * Constructor for the Tank class.
     * Initializes the tank with given coordinates and default health.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation that moves the tank forward.
     */
    public void move() {
        // Simplified movement logic - moving forward by default
        this.y += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return a Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Simplified firing logic - create a bullet above the tank
        return new Bullet(this.x + SIZE / 2, this.y);
    }

    /**
     * Gets the current health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return this.health;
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
        return this.x;
    }

    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the size of the tank.
     *
     * @return the size of the tank
     */
    public int getSize() {
        return SIZE;
    }
}