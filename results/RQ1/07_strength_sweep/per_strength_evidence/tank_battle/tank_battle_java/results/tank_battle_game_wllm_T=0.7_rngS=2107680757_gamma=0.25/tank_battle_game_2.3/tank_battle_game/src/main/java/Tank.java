/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;

    /**
     * Constructor for the Tank class.
     * Initializes the tank at the specified position with default health.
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
     * Moves the tank one step in its current direction.
     * In this simplified implementation, moves right by default.
     */
    public void move() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Fires a bullet from the tank.
     * Returns a new Bullet object if successful, otherwise returns null.
     * 
     * @return Bullet object representing the fired bullet, or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simplified firing logic - in a real game this would depend on cooldown, ammo, etc.
        return new Bullet(this.x, this.y);
    }

    // Getters for tank properties
    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }

    public int getHealth() {
        return this.health;
    }

    /**
     * Sets the health of the tank.
     * 
     * @param health New health value for the tank
     */
    public void setHealth(int health) {
        this.health = health;
    }
}