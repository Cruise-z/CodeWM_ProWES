/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet speed
    private static final int SPEED = 5;
    
    // Bullet dimensions
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor initializes a bullet at the specified position.
     * 
     * @param x The initial x coordinate of the bullet
     * @param y The initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by updating its position.
     * In a real implementation, this would include more complex movement logic.
     */
    public void move() {
        // Simple movement: move right by speed units
        x += SPEED;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return The x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return The y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return The width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return The height
     */
    public int getHeight() {
        return HEIGHT;
    }
}