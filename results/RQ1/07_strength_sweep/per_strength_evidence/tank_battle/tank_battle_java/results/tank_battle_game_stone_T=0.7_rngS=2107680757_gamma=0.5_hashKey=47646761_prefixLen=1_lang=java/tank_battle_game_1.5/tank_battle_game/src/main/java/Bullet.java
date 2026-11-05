/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    
    // Bullet position
    private int x;
    private int y;
    
    // Bullet size
    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    
    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet by a fixed amount in the current direction.
     * In a real implementation, this would include direction handling.
     */
    public void move() {
        // Simple movement - move right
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
     * @return bullet width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the height of the bullet.
     *
     * @return bullet height
     */
    public int getHeight() {
        return HEIGHT;
    }
}