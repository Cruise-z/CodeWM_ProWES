/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet speed
    private static final int SPEED = 10;
    
    // Bullet dimensions
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor for Bullet.
     * 
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet forward.
     * In a real implementation, this would handle movement logic.
     */
    public void move() {
        // For now, we'll just simulate movement by incrementing y position
        // In a full implementation, this would handle direction and boundary checking
        this.y -= SPEED;
    }
    
    /**
     * Gets the bullet's x position.
     * 
     * @return x position
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the bullet's y position.
     * 
     * @return y position
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the bullet's width.
     * 
     * @return width value
     */
    public static int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the bullet's height.
     * 
     * @return height value
     */
    public static int getHeight() {
        return HEIGHT;
    }
}