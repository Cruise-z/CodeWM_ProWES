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
     * @param x The initial x coordinate of the tank
     * @param y The initial y coordinate of the tank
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
        // Random movement for demonstration purposes
        // In a real game, this would be controlled by input
        int direction = (int) (Math.random() * 4); // 0: up, 1: right, 2: down, 3: left
        
        switch (direction) {
            case 0: // Up
                y -= SPEED;
                break;
            case 1: // Right
                x += SPEED;
                break;
            case 2: // Down
                y += SPEED;
                break;
            case 3: // Left
                x -= SPEED;
                break;
        }
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // Simplified firing logic - in a real game, this would depend on cooldown, etc.
        // For now, we'll just create a bullet at the tank's position
        return new Bullet(x, y);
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