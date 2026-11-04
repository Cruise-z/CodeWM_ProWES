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
    private static final int DAMAGE = 10;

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
     * Moves the tank by updating its position.
     * In a real implementation, this would handle input and movement logic.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += SPEED;
    }

    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if successfully fired, null otherwise
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y, DAMAGE);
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
     * Reduces tank's health when hit.
     * 
     * @param damage amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
    }
}