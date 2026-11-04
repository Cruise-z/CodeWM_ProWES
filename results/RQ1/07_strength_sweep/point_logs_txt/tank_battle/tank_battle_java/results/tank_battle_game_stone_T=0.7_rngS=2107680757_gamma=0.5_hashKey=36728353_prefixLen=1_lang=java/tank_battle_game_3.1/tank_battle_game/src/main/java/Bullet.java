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
    private static final int WIDTH = 5;
    
    /** The height of the bullet */
    private static final int HEIGHT = 5;
    
    /** The speed at which the bullet moves */
    private static final int SPEED = 10;
    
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
     * Moves the bullet in the current direction.
     * This implementation moves the bullet upwards.
     */
    public void move() {
        this.y -= SPEED;
    }
    
    /**
     * Gets the bullet's x coordinate.
     *
     * @return the bullet's x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     *
     * @return the bullet's y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the bullet's width.
     *
     * @return the bullet's width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the bullet's height.
     *
     * @return the bullet's height
     */
    public int getHeight() {
        return HEIGHT;
    }
}