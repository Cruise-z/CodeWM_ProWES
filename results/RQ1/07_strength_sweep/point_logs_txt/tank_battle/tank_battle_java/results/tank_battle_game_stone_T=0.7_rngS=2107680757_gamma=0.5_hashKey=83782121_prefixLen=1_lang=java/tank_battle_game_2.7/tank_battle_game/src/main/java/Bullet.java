/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    /**
     * Constructor for Bullet class.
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
     * In a more complex implementation, this could involve velocity or trajectory.
     */
    public void move() {
        // Simple movement - move right by 15 pixels
        this.x += 15;
    }
    
    // Getters for bullet properties
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
}