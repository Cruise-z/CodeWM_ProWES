/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_DISTANCE = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor to initialize a tank with given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank up by the move distance.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank down by the move distance.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the tank left by the move distance.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank right by the move distance.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Generic move method that moves the tank in a direction.
     * This is a simplified version - in a real implementation,
     * this might take a direction parameter.
     */
    public void move() {
        // Example movement logic - in a real game this would be more complex
        // For now, just move in a simple pattern
        moveRight();
        if (this.x > 500) { // Simple boundary check
            this.x = 500;
        }
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object or null if firing fails
     */
    public Bullet fire() {
        // In a real implementation, this might have cooldowns or ammo limits
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Reduces the tank's health when hit.
     *
     * @param damage amount of damage to apply
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}