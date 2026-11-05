/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing functionality.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank at the specified position with default health.
     * 
     * @param x X-coordinate of the tank's initial position
     * @param y Y-coordinate of the tank's initial position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * In a simplified implementation, this moves the tank up by default.
     */
    public void move() {
        // Simple movement logic - move up by default
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object fired from the tank's position
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Reduces the tank's health when it takes damage.
     * 
     * @param damage Amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return Current health points
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Gets the X-coordinate of the tank's position.
     * 
     * @return X-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the Y-coordinate of the tank's position.
     * 
     * @return Y-coordinate
     */
    public int getY() {
        return this.y;
    }
}