/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet dimensions
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor to create a bullet at specified position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Move the bullet by updating its position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement - in a real game this would be more sophisticated
        this.y -= 10;  // Move upward
    }
    
    /**
     * Get the bullet's x coordinate.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Get the bullet's y coordinate.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Get the bullet's width.
     * 
     * @return width value
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Get the bullet's height.
     * 
     * @return height value
     */
    public int getHeight() {
        return HEIGHT;
    }
}