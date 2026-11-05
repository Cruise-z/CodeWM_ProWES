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
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank based on its current direction.
     * In this simple implementation, the tank moves in a fixed pattern.
     */
    public void move() {
        // Simple movement pattern - move right, then down, then left, then up
        if (x < 500) {
            x += SPEED;
        } else if (y < 500) {
            y += SPEED;
        } else if (x > 0) {
            x -= SPEED;
        } else {
            y -= SPEED;
        }
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we'll fire a bullet in the right direction
        return new Bullet(x + 20, y + 10); // Position bullet at tank's front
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

    /**
     * Reduces the tank's health when hit.
     * 
     * @param damage The amount of damage to apply
     */
    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }

    /**
     * Checks if the tank is still alive.
     * 
     * @return true if the tank's health is greater than 0, false otherwise
     */
    public boolean isAlive() {
        return health > 0;
    }
}