/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    /** X coordinate of the tank's position */
    private int x;
    
    /** Y coordinate of the tank's position */
    private int y;
    
    /** Health points of the tank */
    private int health;
    
    /** Width of the tank */
    private static final int WIDTH = 40;
    
    /** Height of the tank */
    private static final int HEIGHT = 40;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank by updating its position.
     * In a real implementation, this would include boundary checking
     * and potentially more complex movement logic.
     */
    public void move() {
        // Simple movement - in a real implementation this would be more complex
        this.x += 5; // Move right
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return A new Bullet object or null if no bullet can be fired
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2);
    }
    
    /**
     * Gets the x coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     * 
     * @return Width of the tank
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     * 
     * @return Height of the tank
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Gets the health points of the tank.
     * 
     * @return Health points
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Sets the health points of the tank.
     * 
     * @param health New health points value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}