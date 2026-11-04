/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    /** The health of the tank */
    private int health;
    
    /** The x coordinate of the tank */
    private int x;
    
    /** The y coordinate of the tank */
    private int y;
    
    /** The width of the tank */
    private static final int WIDTH = 50;
    
    /** The height of the tank */
    private static final int HEIGHT = 50;
    
    /**
     * Constructor for Tank.
     * Initializes the tank with given coordinates and default health.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by 10 units in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simplified movement logic - moves right
        this.x += 10;
    }
    
    /**
     * Fires a bullet from the tank.
     * Returns a new bullet if successful, null otherwise.
     *
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // Simplified firing logic - creates a bullet at tank's position
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2);
    }
    
    /**
     * Gets the tank's health.
     *
     * @return the current health of the tank
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the tank's health.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Gets the tank's x coordinate.
     *
     * @return the x coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the tank's y coordinate.
     *
     * @return the y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the tank.
     *
     * @return the width of the tank
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     *
     * @return the height of the tank
     */
    public int getHeight() {
        return HEIGHT;
    }
}