/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int MAX_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor to create a new tank at specified position.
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
     * Moves the tank up by MOVE_DISTANCE.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank down by MOVE_DISTANCE.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the tank left by MOVE_DISTANCE.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank right by MOVE_DISTANCE.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Moves the tank in the current direction.
     * For simplicity, this implementation moves the tank in a fixed pattern.
     * In a real game, this would be controlled by user input or AI.
     */
    public void move() {
        // Simple movement logic - move right, then down, then left, then up
        if (this.x < 300) {
            moveRight();
        } else if (this.y < 300) {
            moveDown();
        } else if (this.x > 100) {
            moveLeft();
        } else {
            moveUp();
        }
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create a bullet at the tank's position
        return new Bullet(this.x, this.y, true);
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
     * Checks if the tank is destroyed (health <= 0).
     *
     * @return true if tank is destroyed, false otherwise
     */
    public boolean isDestroyed() {
        return this.health <= 0;
    }

    /**
     * Reduces the tank's health when hit.
     *
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }
}