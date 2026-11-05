/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    /** X coordinate of the tank */
    private int x;
    
    /** Y coordinate of the tank */
    private int y;
    
    /** Health points of the tank */
    private int health;
    
    /** Width of the tank */
    private static final int WIDTH = 50;
    
    /** Height of the tank */
    private static final int HEIGHT = 50;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank to a new position.
     * In a real implementation, this would include boundary checking
     * and potentially movement logic based on input.
     */
    public void move() {
        // Simple movement - move right
        this.x += 5;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // Create a new bullet at the tank's position
        return new Bullet(this.x + WIDTH, this.y + HEIGHT / 2);
    }
    
    /**
     * Gets the X coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the tank.
     * 
     * @return Width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the tank.
     * 
     * @return Height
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
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}