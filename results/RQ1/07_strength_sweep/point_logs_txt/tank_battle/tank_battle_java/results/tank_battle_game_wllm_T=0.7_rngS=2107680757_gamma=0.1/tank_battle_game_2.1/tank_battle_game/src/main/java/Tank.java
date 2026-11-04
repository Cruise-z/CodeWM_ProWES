/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for the Tank class.
     * Initializes the tank with specified position and default health.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * This method updates the tank's x and y coordinates.
     */
    public void move() {
        // Simple movement logic - move right
        x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * This method creates and returns a new bullet at the tank's current position.
     * 
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        return new Bullet(x, y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return health;
    }
}