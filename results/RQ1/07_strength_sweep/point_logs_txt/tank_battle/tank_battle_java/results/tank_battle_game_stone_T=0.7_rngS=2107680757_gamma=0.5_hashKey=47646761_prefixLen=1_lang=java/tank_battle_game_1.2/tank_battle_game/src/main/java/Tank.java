/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    /**
     * Constructor to initialize a tank with given position.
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
     * Moves the tank by one unit in the current direction.
     * In a simplified implementation, this moves the tank up.
     */
    public void move() {
        // Simple movement logic - move up by 1 unit
        this.y -= 1;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object fired from the tank
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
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
}