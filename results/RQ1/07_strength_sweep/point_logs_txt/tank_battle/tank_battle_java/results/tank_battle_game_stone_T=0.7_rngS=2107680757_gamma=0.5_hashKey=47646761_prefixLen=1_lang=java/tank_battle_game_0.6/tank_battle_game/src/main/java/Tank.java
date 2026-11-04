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
    private static final int DAMAGE = 20;

    /**
     * Constructor for the Tank class.
     * 
     * @param x initial x position
     * @param y initial y position
     * @param health initial health points
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }

    /**
     * Moves the tank in the current direction.
     * This is a simplified implementation that moves the tank in a fixed pattern.
     */
    public void move() {
        // Simple movement logic - move right, then down, then left, then up
        if (x < 500) {
            x += SPEED;
        } else if (y < 500) {
            y += SPEED;
        } else if (x > 0) {
            x -= SPEED;
        } else if (y > 0) {
            y -= SPEED;
        }
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // Simplified firing logic - fire bullet in the direction the tank is facing
        // For now, we'll just fire upward
        return new Bullet(x, y, -SPEED);
    }

    /**
     * Reduces the tank's health when it takes damage.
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
     * Gets the current x position of the tank.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y position of the tank.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the current health of the tank.
     * 
     * @return health points
     */
    public int getHealth() {
        return health;
    }
}