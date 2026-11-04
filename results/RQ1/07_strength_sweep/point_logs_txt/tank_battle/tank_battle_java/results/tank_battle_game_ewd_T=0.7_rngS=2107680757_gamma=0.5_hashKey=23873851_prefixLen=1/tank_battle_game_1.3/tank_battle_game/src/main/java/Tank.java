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
    
    // Tank dimensions
    private static final int WIDTH = 50;
    private static final int HEIGHT = 50;
    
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
     * In a real implementation, this would handle input and movement logic.
     */
    public void move() {
        // For now, we'll just simulate movement by incrementing x position
        // In a full implementation, this would handle input and boundary checking
        this.x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Simple implementation - create a bullet at the tank's position
        // In a full implementation, this might check ammo, cooldown, etc.
        return new Bullet(x + WIDTH / 2, y + HEIGHT / 2);
    }
    
    /**
     * Gets the tank's x position.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the tank's y position.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the tank's health.
     * 
     * @return health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the tank's health.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Gets the tank's width.
     * 
     * @return width value
     */
    public static int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the tank's height.
     * 
     * @return height value
     */
    public static int getHeight() {
        return HEIGHT;
    }
}