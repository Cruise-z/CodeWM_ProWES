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
     * Move the bullet.
     * Updates the bullet's position based on its speed.
     */
    public void move() {
        // Simple movement logic - move upward (negative y direction)
        this.y -= SPEED;
    }
    
    /**
     * Get the bullet's x coordinate.
     *
     * @return the x coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the bullet's y coordinate.
     *
     * @return the y coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the bullet's width.
     *
     * @return the width of the bullet
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Get the bullet's height.
     *
     * @return the height of the bullet
     */
    public int getHeight() {
        return HEIGHT;
    }
}