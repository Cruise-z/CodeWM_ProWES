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
     * In a real implementation, this would include movement logic
     * and boundary checking.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        // and include boundary checking and collision detection
        this.x += 5; // Move right by 5 units
        this.y += 5; // Move down by 5 units
    }
    
    /**
     * Fires a bullet from the tank.
     *
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's current position
        return new Bullet(this.x, this.y);
    }
    
    // Getters for tank properties
    
    /**
     * Gets the x position of the tank.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y position of the tank.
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