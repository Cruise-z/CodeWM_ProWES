/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement behavior.
 */
public class Bullet {
    
    /** The x-coordinate of the bullet's position */
    private int x;
    
    /** The y-coordinate of the bullet's position */
    private int y;
    
    /** The speed at which the bullet moves */
    private static final int SPEED = 10;
    
    /**
     * Constructor to initialize a bullet at a given position.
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
     * For simplicity, this implementation moves the bullet upwards.
     */
    public void move() {
        // Move bullet upwards (decrease y coordinate)
        this.y -= SPEED;
    }
    
    /**
     * Gets the x-coordinate of the bullet's position.
     * 
     * @return The x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet's position.
     * 
     * @return The y-coordinate
     */
    public int getY() {
        return y;
    }
}