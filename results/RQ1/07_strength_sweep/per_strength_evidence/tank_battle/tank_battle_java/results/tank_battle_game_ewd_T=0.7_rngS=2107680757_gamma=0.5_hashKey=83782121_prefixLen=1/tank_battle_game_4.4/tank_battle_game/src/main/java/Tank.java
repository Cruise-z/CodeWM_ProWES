/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank dimensions
    private static final int WIDTH = 40;
    private static final int HEIGHT = 40;

    /**
     * Constructor initializes a tank at the specified position.
     *
     * @param x the x coordinate of the tank's position
     * @param y the y coordinate of the tank's position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }

    /**
     * Moves the tank by a fixed amount in the current direction.
     * In a real implementation, this would respond to input.
     */
    public void move() {
        // Simple movement - move right by 5 pixels
        x += 5;
    }

    /**
     * Fires a bullet from the tank.
     *
     * @return a new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(x + WIDTH, y + HEIGHT / 2);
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
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the tank.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }

    /**
     * Gets the health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
}