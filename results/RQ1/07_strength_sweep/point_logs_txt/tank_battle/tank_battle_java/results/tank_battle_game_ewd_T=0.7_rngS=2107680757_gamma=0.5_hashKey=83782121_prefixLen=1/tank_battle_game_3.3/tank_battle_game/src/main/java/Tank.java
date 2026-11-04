/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor initializes a tank at the specified position with default health.
     *
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Moves the tank one step in the current direction.
     * This is a basic implementation; in a full game, this would consider
     * direction and possibly terrain.
     */
    public void move() {
        // Basic movement: move right by default
        this.x += MOVE_DISTANCE;
    }

    /**
     * Moves the tank towards a target position.
     *
     * @param targetX X coordinate of the target position
     * @param targetY Y coordinate of the target position
     */
    public void moveTowards(int targetX, int targetY) {
        // Simple AI: move towards the target
        if (this.x < targetX) {
            this.x += MOVE_DISTANCE;
        } else if (this.x > targetX) {
            this.x -= MOVE_DISTANCE;
        }

        if (this.y < targetY) {
            this.y += MOVE_DISTANCE;
        } else if (this.y > targetY) {
            this.y -= MOVE_DISTANCE;
        }
    }

    /**
     * Fires a bullet from the tank's current position.
     *
     * @return A new Bullet instance fired from this tank
     */
    public Bullet fire() {
        return new Bullet(this.x, this.y);
    }

    /**
     * Gets the current x coordinate of the tank.
     *
     * @return X coordinate of the tank
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     *
     * @return Y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }

    /**
     * Gets the current health of the tank.
     *
     * @return Health points of the tank
     */
    public int getHealth() {
        return this.health;
    }
}