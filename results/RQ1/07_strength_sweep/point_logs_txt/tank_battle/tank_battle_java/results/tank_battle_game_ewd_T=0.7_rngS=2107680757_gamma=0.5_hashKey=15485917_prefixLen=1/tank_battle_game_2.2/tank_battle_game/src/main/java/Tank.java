/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing actions.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int SPEED = 5;
    private static final int BULLET_SPEED = 10;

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
        // Simple movement logic - moves right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x, this.y, BULLET_SPEED);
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

    // Setter for health
    public void setHealth(int health) {
        this.health = health;
    }
}