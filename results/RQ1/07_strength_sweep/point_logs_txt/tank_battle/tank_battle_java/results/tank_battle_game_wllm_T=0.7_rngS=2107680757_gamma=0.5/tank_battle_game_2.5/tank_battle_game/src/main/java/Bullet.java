/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for the Bullet class.
     * Initializes the bullet with specified position.
     *
     * @param x Initial x-coordinate of the bullet
     * @param y Initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a simple implementation that moves the bullet by 15 units in a fixed direction.
     * In a real game, this would likely be controlled by velocity and direction.
     */
    public void move() {
        // Simple movement logic - move up by 15 units each time
        this.y -= 15;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     *
     * @return The x-coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     *
     * @return The y-coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
}