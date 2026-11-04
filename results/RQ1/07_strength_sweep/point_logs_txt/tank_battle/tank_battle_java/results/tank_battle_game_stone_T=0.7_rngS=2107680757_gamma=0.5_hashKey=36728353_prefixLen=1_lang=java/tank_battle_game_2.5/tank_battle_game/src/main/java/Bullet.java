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
     * In a full implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement logic - moves right by the bullet's speed
        this.x += SPEED;
    }
    
    /**
     * Gets the bullet's x coordinate.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the bullet's width.
     *
     * @return the width
     */
    public static int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the bullet's height.
     *
     * @return the height
     */
    public static int getHeight() {
        return HEIGHT;
    }
}