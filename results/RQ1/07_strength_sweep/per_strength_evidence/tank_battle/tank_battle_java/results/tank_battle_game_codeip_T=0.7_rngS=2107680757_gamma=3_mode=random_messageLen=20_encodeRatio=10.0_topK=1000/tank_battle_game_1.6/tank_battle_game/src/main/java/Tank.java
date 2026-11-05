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
     * Constructor for Tank class.
     * 
     * @param x initial x position of the tank
     * @param y initial y position of the tank
     * @param health initial health of the tank
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would involve more complex movement logic.
     */
    public void move() {
        // Simple movement - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x position of the tank.
     * 
     * @return x position
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y position of the tank.
     * 
     * @return y position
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