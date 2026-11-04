/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    /** The x coordinate of the bullet */
    private int x;
    
    /** The y coordinate of the bullet */
    private int y;
    
    /** The width of the bullet */
    private static final int WIDTH = 10;
    
    /** The height of the bullet */
    private static final int HEIGHT = 5;
    
    /** The speed of the bullet */
    private static final int SPEED = 20;
    
    /**
     * Constructor for Bullet.
     * Initializes the bullet with given coordinates.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet forward by its speed.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simplified movement logic - moves right
        this.x += SPEED;
    }
    
    /**
     * Gets the bullet's x coordinate.
     *
     * @return the x coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     *
     * @return the y coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the bullet.
     *
     * @return the width of the bullet
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     *
     * @return the height of the bullet
     */
    public int getHeight() {
        return HEIGHT;
    }
}