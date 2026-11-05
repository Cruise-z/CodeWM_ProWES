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
     * Constructor for Tank.
     * 
     * @param x initial x position
     * @param y initial y position
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Move the tank to a new position.
     * In a real implementation, this would include boundary checking and movement logic.
     */
    public void move() {
        // For simplicity, we'll just increment the x position
        // In a full implementation, this would handle movement with boundary checks
        this.x += 5;
    }
    
    /**
     * Fire a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we'll create a bullet at the tank's current position
        // In a full implementation, this would create a bullet with appropriate direction and velocity
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Get the current x position of the tank.
     * 
     * @return x position
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the current y position of the tank.
     * 
     * @return y position
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return this.health;
    }
}