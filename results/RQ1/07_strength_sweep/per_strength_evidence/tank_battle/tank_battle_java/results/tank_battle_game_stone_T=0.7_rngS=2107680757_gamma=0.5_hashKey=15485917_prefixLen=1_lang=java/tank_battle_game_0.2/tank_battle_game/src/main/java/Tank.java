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
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Move the tank in the current direction.
     * This is a simplified implementation that moves the tank randomly.
     */
    public void move() {
        // Move randomly within bounds (simplified logic)
        this.x += (int) (Math.random() * SPEED * 2) - SPEED;
        this.y += (int) (Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fire a bullet from the tank.
     * 
     * @return a new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simplified firing logic - create a bullet at tank's position
        return new Bullet(this.x, this.y);
    }

    /**
     * Get the current x coordinate of the tank.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Get the current y coordinate of the tank.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Get the health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Set the health of the tank.
     * 
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}