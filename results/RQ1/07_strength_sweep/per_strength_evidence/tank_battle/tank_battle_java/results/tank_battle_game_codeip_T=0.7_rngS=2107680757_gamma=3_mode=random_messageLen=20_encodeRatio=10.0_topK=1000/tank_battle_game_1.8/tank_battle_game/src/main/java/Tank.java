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
        // For now, just incrementing the x coordinate
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Simple firing logic - create a bullet at current tank position
        // In a real game, this would depend on tank state and cooldown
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