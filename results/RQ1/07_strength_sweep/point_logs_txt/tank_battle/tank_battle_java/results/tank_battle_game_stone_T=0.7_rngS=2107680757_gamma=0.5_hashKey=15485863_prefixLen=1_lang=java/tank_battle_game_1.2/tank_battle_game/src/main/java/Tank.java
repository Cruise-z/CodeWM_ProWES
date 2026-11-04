/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing logic.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor for Tank.
     * Initializes the tank with given position and default health.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank to a new position.
     * In this simplified implementation, the tank moves diagonally.
     */
    public void move() {
        // Simple movement logic - move diagonally
        this.x += 5;
        this.y += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, otherwise returns null.
     * 
     * @return a new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple firing logic - create a bullet at current position
        return new Bullet(this.x, this.y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x coordinate of the tank.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return health;
    }
}