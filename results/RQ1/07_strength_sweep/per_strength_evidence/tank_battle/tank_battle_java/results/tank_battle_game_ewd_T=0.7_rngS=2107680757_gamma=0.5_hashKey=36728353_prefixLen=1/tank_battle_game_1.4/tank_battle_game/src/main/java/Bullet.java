/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and properties.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Default bullet size
    private static final int BULLET_WIDTH = 5;
    private static final int BULLET_HEIGHT = 5;

    /**
     * Constructor to initialize a bullet with given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet to a new position.
     * In a real implementation, this would include movement logic with direction and speed.
     */
    public void move() {
        // Simple movement logic - moving upward
        this.y -= 10;
    }

    /**
     * Get the bullet's current x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the bullet's current y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the bullet's width.
     *
     * @return bullet width
     */
    public int getWidth() {
        return BULLET_WIDTH;
    }

    /**
     * Get the bullet's height.
     *
     * @return bullet height
     */
    public int getHeight() {
        return BULLET_HEIGHT;
    }
}