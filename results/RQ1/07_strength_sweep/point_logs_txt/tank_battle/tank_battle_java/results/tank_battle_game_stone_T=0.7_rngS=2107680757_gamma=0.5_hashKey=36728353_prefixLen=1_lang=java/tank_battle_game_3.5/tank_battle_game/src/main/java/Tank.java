/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    /** The health of the tank */
    private int health;
    
    /** The x coordinate of the tank's position */
    private int x;
    
    /** The y coordinate of the tank's position */
    private int y;
    
    /** The width of the tank */
    private static final int WIDTH = 50;
    
    /** The height of the tank */
    private static final int HEIGHT = 50;
    
    /**
     * Constructor for Tank class.
     * Initializes the tank with given coordinates and default health.
     *
     * @param x the initial x coordinate of the tank
     * @param y the initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by a fixed amount in both x and y directions.
     * This is a simplified movement implementation for demonstration purposes.
     */
    public void move() {
        // Move tank by 10 units in both directions
        this.x += 10;
        this.y += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new Bullet object if successful, otherwise returns null.
     *
     * @return Bullet object representing the fired bullet or null if failed
     */
    public Bullet fire() {
        // Simplified firing logic - in a real game this would depend on cooldown, etc.
        if (this.health > 0) {
            // Return a new bullet at the tank's current position
            return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
        }
        return null;
    }
    
    /**
     * Gets the current health of the tank.
     *
     * @return the health value
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the health of the tank.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Gets the x coordinate of the tank.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the tank.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}