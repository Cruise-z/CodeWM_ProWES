/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement behavior.
 */
public class Bullet {
    
    /** X coordinate of the bullet */
    private int x;
    
    /** Y coordinate of the bullet */
    private int y;
    
    /** Width of the bullet */
    private static final int WIDTH = 10;
    
    /** Height of the bullet */
    private static final int HEIGHT = 5;
    
    /** Speed of the bullet */
    private static final int SPEED = 10;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial X coordinate
     * @param y Initial Y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet to a new position.
     * In a real implementation, this would include boundary checking
     * and potentially movement logic based on direction.
     */
    public void move() {
        // Simple movement - move right
        this.x += SPEED;
    }
    
    /**
     * Gets the X coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the Y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return Width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return Height
     */
    public int getHeight() {
        return HEIGHT;
    }
}