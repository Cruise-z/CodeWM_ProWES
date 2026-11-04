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
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor initializes a tank at the specified position with full health.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank in the current direction.
     * In this simplified implementation, the tank moves randomly.
     */
    public void move() {
        // Random movement for demonstration
        this.x += (int) (Math.random() * SPEED * 2) - SPEED;
        this.y += (int) (Math.random() * SPEED * 2) - SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Simplified firing - always returns a bullet for this example
        return new Bullet(this.x, this.y);
    }

    // Getters for testing purposes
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