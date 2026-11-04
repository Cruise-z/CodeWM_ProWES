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
     * Move the tank.
     * In a real implementation, this would update the tank's position based on input.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        this.x += 5;
        this.y += 5;
    }
    
    /**
     * Fire a bullet from the tank.
     * Returns a new bullet object that can be added to the game.
     *
     * @return a new Bullet object
     */
    public Bullet fire() {
        // Create and return a new bullet at the tank's position
        return new Bullet(this.x + WIDTH / 2, this.y + HEIGHT / 2);
    }
    
    /**
     * Get the tank's health.
     *
     * @return the current health of the tank
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Get the tank's x coordinate.
     *
     * @return the x coordinate of the tank
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the tank's y coordinate.
     *
     * @return the y coordinate of the tank
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the tank's width.
     *
     * @return the width of the tank
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Get the tank's height.
     *
     * @return the height of the tank
     */
    public int getHeight() {
        return HEIGHT;
    }
}