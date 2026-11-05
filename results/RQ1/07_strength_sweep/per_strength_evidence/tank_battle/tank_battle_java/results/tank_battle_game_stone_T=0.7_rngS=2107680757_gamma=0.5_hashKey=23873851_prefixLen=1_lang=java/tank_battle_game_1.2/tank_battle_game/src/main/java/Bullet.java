/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet.
     * Initializes bullet at given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the bullet to a new position.
     * In a real implementation, this would contain movement logic
     * based on direction or velocity.
     */
    public void move() {
        // Simple movement logic - move right by 10 units
        this.x += 10;
    }
    
    /**
     * Get the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}