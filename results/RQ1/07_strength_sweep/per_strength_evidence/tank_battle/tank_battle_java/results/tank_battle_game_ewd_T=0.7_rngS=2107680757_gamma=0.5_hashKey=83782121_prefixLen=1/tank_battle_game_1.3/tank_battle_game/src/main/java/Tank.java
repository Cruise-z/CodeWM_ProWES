/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Default values
    private static final int DEFAULT_HEALTH = 100;
    private static final int DEFAULT_SPEED = 5;

    /**
     * Constructor initializes a tank at the specified position.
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
     * This method updates the tank's position.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += DEFAULT_SPEED;
    }

    /**
     * Fire a bullet from the tank.
     * This method creates and returns a new bullet.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }

    // Getters
    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getHealth() {
        return health;
    }

    // Setters
    public void setX(int x) {
        this.x = x;
    }

    public void setY(int y) {
        this.y = y;
    }

    public void setHealth(int health) {
        this.health = health;
    }
}