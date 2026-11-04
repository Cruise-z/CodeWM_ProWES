/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor to initialize a bullet with given position.
     * 
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * This is a simple implementation that moves the bullet by 10 units in the x direction.
     * In a real game, this would likely involve more complex movement logic.
     */
    public void move() {
        // Simple movement logic - move by 10 units in x direction
        this.x += 10;
    }
    
    // Getters for bullet properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}