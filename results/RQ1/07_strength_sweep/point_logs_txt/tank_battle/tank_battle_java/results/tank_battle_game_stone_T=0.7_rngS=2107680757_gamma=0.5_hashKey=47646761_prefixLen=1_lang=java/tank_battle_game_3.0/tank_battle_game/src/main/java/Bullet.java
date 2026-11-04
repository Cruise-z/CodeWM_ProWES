/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    
    /** The x-coordinate of the bullet's position */
    private int x;
    
    /** The y-coordinate of the bullet's position */
    private int y;
    
    /** The speed of the bullet */
    private static final int SPEED = 20;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x The initial x-coordinate of the bullet
     * @param y The initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by incrementing its y coordinate.
     * In a real implementation, this would include boundary checking
     * and more sophisticated movement logic.
     */
    public void move() {
        this.y -= SPEED;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return this.y;
    }
}