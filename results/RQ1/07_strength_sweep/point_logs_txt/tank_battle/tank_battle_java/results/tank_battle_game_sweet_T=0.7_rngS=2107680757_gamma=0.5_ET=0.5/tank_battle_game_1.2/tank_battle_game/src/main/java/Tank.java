/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing functionality.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Default constructor for Tank class.
     * Initializes tank at position (0, 0) with full health.
     */
    public Tank() {
        this.x = 0;
        this.y = 0;
        this.health = 100;
    }
    
    /**
     * Constructor for Tank class with specified initial position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank to a new position.
     * This is a simple implementation that moves the tank by 10 units in each direction.
     */
    public void move() {
        // Simple movement logic - move 10 units in each direction
        this.x += 10;
        this.y += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Creates and returns a new bullet at the tank's current position.
     *
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
}