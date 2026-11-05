/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default bullet size
    private static final int BULLET_WIDTH = 10;
    private static final int BULLET_HEIGHT = 5;

    /**
     * Constructor initializes a bullet at the specified position.
     * 
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet one step in its current direction.
     * In a simplified implementation, this moves the bullet right.
     */
    public void move() {
        // Simple movement logic - move right
        this.x += 10;
    }

    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the bullet.
     * 
     * @return the bullet width
     */
    public int getWidth() {
        return BULLET_WIDTH;
    }

    /**
     * Gets the height of the bullet.
     * 
     * @return the bullet height
     */
    public int getHeight() {
        return BULLET_HEIGHT;
    }
}