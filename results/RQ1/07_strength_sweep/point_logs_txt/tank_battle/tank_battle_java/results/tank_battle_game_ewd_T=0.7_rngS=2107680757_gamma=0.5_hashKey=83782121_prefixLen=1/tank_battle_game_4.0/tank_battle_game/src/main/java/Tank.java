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
     * Constructor initializes a tank at the specified position.
     *
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank based on its current direction.
     * In this simplified implementation, it moves randomly.
     */
    public void move() {
        // Simple movement logic - move in random directions
        int direction = (int)(Math.random() * 4); // 0: up, 1: right, 2: down, 3: left
        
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
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // In a more complex implementation, this would create a bullet
        // at the tank's current position and direction
        return new Bullet(x, y);
    }

    // Getter methods for testing purposes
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