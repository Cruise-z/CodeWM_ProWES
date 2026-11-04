/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet dimensions
    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // Simple movement logic - move right
        x += 10;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return height
     */
    public int getHeight() {
        return HEIGHT;
    }
}