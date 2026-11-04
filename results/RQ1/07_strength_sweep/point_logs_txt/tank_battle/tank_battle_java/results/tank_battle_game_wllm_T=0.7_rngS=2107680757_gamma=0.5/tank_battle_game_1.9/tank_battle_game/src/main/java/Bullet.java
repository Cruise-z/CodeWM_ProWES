/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet's position coordinates
    private int x;
    private int y;
    
    // Bullet's dimensions
    private int width;
    private int height;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.width = 10;
        this.height = 10;
    }
    
    /**
     * Moves the bullet to a new position.
     * In this simplified implementation, the bullet moves right by 15 units.
     */
    public void move() {
        this.x += 15;
    }
    
    /**
     * Gets the bullet's x coordinate.
     * 
     * @return X coordinate of the bullet
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the bullet's y coordinate.
     * 
     * @return Y coordinate of the bullet
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the bullet's width.
     * 
     * @return Width of the bullet
     */
    public int getWidth() {
        return this.width;
    }
    
    /**
     * Gets the bullet's height.
     * 
     * @return Height of the bullet
     */
    public int getHeight() {
        return this.height;
    }
}