/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank position
    private int x;
    private int y;
    
    // Tank health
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
        this.health = 100;
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would handle movement logic
     * based on input or AI decisions.
     */
    public void move() {
        // For now, just increment the x position
        // In a real implementation, this would include proper movement logic
        this.x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object if firing is successful, null otherwise
     */
    public Bullet fire() {
        // For now, just create a new bullet at current tank position
        // In a real implementation, this would include proper firing logic
        return new Bullet(this.x, this.y);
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
     * Gets the health of the tank.
     * 
     * @return health value
     */
    public int getHealth() {
        return health;
    }
}