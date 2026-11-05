/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int SPEED = 10;
    
    /**
     * Constructor for the Bullet class.
     * Initializes a bullet at the specified position.
     *
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet forward based on its current direction.
     * This is a simplified movement implementation.
     */
    public void move() {
        // In a more complex implementation, this would handle actual movement logic
        // For now, we'll just simulate movement by changing position
        this.y -= SPEED;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     *
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     *
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
}