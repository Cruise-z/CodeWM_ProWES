/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement behavior.
 */
public class Bullet {
    
    /** X coordinate of the bullet's position */
    private int x;
    
    /** Y coordinate of the bullet's position */
    private int y;
    
    /** Width of the bullet */
    private static final int WIDTH = 10;
    
    /** Height of the bullet */
    private static final int HEIGHT = 4;
    
    /** Speed of the bullet */
    private static final int SPEED = 10;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by updating its position.
     * In a real implementation, this would include boundary checking
     * and potentially more complex movement logic.
     */
    public void move() {
        // Simple movement - move the bullet to the right
        this.x += SPEED;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return Width of the bullet
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return Height of the bullet
     */
    public int getHeight() {
        return HEIGHT;
    }
}