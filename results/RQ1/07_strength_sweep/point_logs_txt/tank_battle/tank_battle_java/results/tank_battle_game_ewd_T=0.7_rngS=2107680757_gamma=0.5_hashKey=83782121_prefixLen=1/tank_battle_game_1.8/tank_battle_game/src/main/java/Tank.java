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
    private static final int SIZE = 30;

    /**
     * Constructor initializes a tank with given position and health.
     *
     * @param x      Initial x-coordinate of the tank
     * @param y      Initial y-coordinate of the tank
     * @param health Initial health of the tank
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank based on its current direction.
     * In a real implementation, this would handle user input.
     */
    public void move() {
        // For simplicity, we'll move randomly in this basic implementation
        // In a full implementation, this would respond to user input
        x += (int) (Math.random() * SPEED * 2) - SPEED;
        y += (int) (Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * In a real implementation, this would create a bullet at the tank's position.
     *
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we'll just return a new bullet at current position
        // In a full implementation, this would create a bullet in the direction the tank is facing
        return new Bullet(x, y, 10); // Example bullet creation
    }

    /**
     * Gets the x-coordinate of the tank.
     *
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the tank.
     *
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return health;
    }

    /**
     * Sets the health of the tank.
     *
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }

    /**
     * Gets the size of the tank.
     *
     * @return size of the tank
     */
    public int getSize() {
        return SIZE;
    }
}