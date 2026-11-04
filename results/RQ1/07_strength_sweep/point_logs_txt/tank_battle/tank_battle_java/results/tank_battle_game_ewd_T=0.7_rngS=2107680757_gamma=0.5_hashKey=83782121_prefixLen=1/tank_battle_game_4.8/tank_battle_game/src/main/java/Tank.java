/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int SPEED = 5;
    private static final int DEFAULT_HEALTH = 100;

    /**
     * Constructor initializes a tank at the specified position with default health.
     *
     * @param x The initial x coordinate of the tank
     * @param y The initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank in the current direction.
     * In a more complete implementation, this would consider direction and obstacles.
     */
    public void move() {
        // For simplicity, move randomly in this basic implementation
        x += (int)(Math.random() * SPEED * 2) - SPEED;
        y += (int)(Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * In a more complete implementation, this would create a bullet in the direction the tank is facing.
     *
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // For simplicity, fire a bullet at a fixed direction
        return new Bullet(x, y, 1, 0); // Fire rightward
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
}