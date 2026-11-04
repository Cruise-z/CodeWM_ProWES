/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing functionality.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int SPEED = 5;
    private static final int SIZE = 40;

    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x-coordinate of the tank
     * @param y Initial y-coordinate of the tank
     * @param health Initial health points of the tank
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right and down
        x += SPEED;
        y += SPEED;
    }

    /**
     * Makes the tank fire a bullet.
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(x + SIZE / 2, y + SIZE / 2);
    }

    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return y-coordinate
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
     * Sets the health of the tank.
     * 
     * @param health New health points
     */
    public void setHealth(int health) {
        this.health = health;
    }
}