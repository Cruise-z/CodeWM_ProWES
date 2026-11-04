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
     * In this simplified implementation, it moves randomly.
     */
    public void move() {
        // Random movement for demonstration
        int dx = (int) (Math.random() * 3) - 1; // -1, 0, or 1
        int dy = (int) (Math.random() * 3) - 1; // -1, 0, or 1
        
        x += dx * SPEED;
        y += dy * SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Simplified firing - always fires in a random direction
        double angle = Math.random() * 2 * Math.PI;
        int dx = (int) (Math.cos(angle) * 10); // Bullet speed
        int dy = (int) (Math.sin(angle) * 10);
        
        return new Bullet(x, y, dx, dy);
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