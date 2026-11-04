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
     * This is a simplified movement implementation.
     */
    public void move() {
        // In a more complex implementation, this would handle direction and movement logic
        // For now, we just move the tank slightly
        this.x += SPEED;
        this.y += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // In a more complete implementation, this would create a bullet at the tank's position
        // and set its initial direction based on the tank's facing direction
        return new Bullet(x, y, 0, -10);  // Example: fire upward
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
        return WIDTH;
    }

    public int getHeight() {
        return HEIGHT;
    }
}