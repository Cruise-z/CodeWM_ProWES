/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    
    /** The x-coordinate of the tank's position */
    private int x;
    
    /** The y-coordinate of the tank's position */
    private int y;
    
    /** The health points of the tank */
    private int health;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x The initial x-coordinate of the tank
     * @param y The initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by incrementing its x and y coordinates.
     * In a real implementation, this would include boundary checking
     * and more sophisticated movement logic.
     */
    public void move() {
        this.x += 10;
        this.y += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this might check if the tank can fire
        // and return null if not, or create a bullet at the tank's position
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return The health points
     */
    public int getHealth() {
        return this.health;
    }
}