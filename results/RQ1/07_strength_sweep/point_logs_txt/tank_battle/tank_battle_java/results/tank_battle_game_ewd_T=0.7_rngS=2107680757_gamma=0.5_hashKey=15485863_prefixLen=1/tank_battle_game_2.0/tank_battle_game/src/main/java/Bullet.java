/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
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
     * Constructor to initialize a bullet with given position.
     * 
     * @param x initial x-coordinate of the bullet
     * @param y initial y-coordinate of the bullet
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
        // Simple movement - move upward
        this.y -= SPEED;
    }
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the width of the bullet.
     * 
     * @return width value
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     * 
     * @return height value
     */
    public int getHeight() {
        return HEIGHT;
    }
}