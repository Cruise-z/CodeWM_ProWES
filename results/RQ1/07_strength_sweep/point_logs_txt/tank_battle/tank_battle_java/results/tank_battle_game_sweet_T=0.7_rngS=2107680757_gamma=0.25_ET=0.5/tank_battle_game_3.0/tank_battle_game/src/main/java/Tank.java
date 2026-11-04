/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default tank size
    private static final int TANK_WIDTH = 40;
    private static final int TANK_HEIGHT = 40;

    /**
     * Constructor for the Tank class.
     * Initializes the tank at the specified position with full health.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }

    /**
     * Moves the tank one unit in the current direction.
     * This is a simplified implementation for demonstration purposes.
     */
    public void move() {
        // Simple movement logic - move right by 10 units each time
        this.x += 10;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet object if successful, otherwise returns null.
     *
     * @return Bullet object representing the fired bullet, or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple firing logic - create a bullet at the tank's position
        return new Bullet(this.x + TANK_WIDTH, this.y + TANK_HEIGHT / 2);
    }

    // Getters for tank properties
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    public int getWidth() {
        return TANK_WIDTH;
    }

    public int getHeight() {
        return TANK_HEIGHT;
    }
}