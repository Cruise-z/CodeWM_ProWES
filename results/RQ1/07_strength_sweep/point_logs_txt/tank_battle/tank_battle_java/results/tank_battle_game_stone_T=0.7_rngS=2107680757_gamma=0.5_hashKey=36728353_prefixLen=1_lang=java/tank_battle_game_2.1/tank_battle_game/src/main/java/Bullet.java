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
     * In a full implementation, this would handle movement based on direction.
     */
    public void move() {
        // For simplicity, moving right by the bullet's speed each time
        this.x += SPEED;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the bullet.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}