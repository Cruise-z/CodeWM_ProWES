/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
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
     * Constructor to create a new tank at the specified position.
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
     * This is a simple implementation - in a full game this would involve
     * more complex movement logic.
     */
    public void move() {
        // Simple movement logic - moving right
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object representing the fired bullet
     */
    public Bullet fire() {
        // Create a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Applies damage to the tank.
     * 
     * @param damage Amount of damage to apply
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Gets the current X-coordinate of the tank.
     * 
     * @return X-coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current Y-coordinate of the tank.
     * 
     * @return Y-coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return Health points
     */
    public int getHealth() {
        return this.health;
    }
}