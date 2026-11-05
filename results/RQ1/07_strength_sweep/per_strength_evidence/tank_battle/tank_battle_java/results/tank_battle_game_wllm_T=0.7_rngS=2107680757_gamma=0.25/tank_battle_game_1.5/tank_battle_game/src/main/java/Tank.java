/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement, firing, health management, and position tracking.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor to initialize a tank at a given position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }

    /**
     * Move the tank in the current direction.
     * This is a basic implementation that moves the tank by a fixed distance.
     */
    public void move() {
        // Basic movement logic - can be extended with direction tracking
        this.x += MOVE_DISTANCE;
        this.y += MOVE_DISTANCE;
    }

    /**
     * Move the tank towards a target position.
     * 
     * @param targetX x coordinate of the target position
     * @param targetY y coordinate of the target position
     */
    public void moveTowards(int targetX, int targetY) {
        // Simple AI movement towards target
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
     * Move the tank towards another tank.
     * 
     * @param target the tank to move towards
     */
    public void moveTowards(Tank target) {
        if (target != null) {
            moveTowards(target.getX(), target.getY());
        }
    }

    /**
     * Fire a bullet from the tank.
     * 
     * @return a new Bullet object fired from the tank's position
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }

    /**
     * Reduce the tank's health when it takes damage.
     * 
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Get the current health of the tank.
     * 
     * @return current health value
     */
    public int getHealth() {
        return this.health;
    }

    /**
     * Get the current x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the position of the tank as a simple coordinate pair.
     * 
     * @return an array containing [x, y] coordinates
     */
    public int[] getPosition() {
        return new int[]{this.x, this.y};
    }
}