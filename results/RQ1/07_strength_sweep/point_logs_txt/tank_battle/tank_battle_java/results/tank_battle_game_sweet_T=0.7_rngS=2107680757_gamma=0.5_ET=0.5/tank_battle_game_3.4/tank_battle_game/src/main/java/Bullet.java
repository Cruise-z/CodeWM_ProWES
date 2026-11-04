/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor initializes a bullet with given position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a simple implementation that moves the bullet by 15 units in the x direction.
     */
    public void move() {
        // Simple movement logic - move right by 15 units
        this.x += 15;
    }
    
    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}