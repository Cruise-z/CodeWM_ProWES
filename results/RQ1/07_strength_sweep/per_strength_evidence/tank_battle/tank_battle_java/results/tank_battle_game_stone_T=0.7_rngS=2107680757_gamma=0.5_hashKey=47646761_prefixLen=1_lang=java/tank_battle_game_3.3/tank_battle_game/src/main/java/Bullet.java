/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    
    /** The x-coordinate of the bullet's position */
    private int x;
    
    /** The y-coordinate of the bullet's position */
    private int y;
    
    /** The speed at which the bullet moves */
    private static final int SPEED = 10;
    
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
     * Moves the bullet forward.
     * In a simplified implementation, this moves the bullet
     * by the defined speed in the upward direction (y decreases).
     */
    public void move() {
        // Simple movement: move upward
        this.y -= SPEED;
    }
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
}