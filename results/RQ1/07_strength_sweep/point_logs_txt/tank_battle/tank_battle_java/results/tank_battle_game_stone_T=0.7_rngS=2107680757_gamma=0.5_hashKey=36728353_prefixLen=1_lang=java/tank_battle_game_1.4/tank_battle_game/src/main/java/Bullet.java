/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement within the game world.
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
     * In a real implementation, this would include movement logic
     * and boundary checking.
     */
    public void move() {
        // Simple movement logic - in a real game this would be more complex
        // For now just incrementing position upwards (assuming y-axis increases downward)
        this.y -= 10;
    }

    /**
     * Get the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }

    /**
     * Get the width of the bullet.
     *
     * @return bullet width
     */
    public int getWidth() {
        return BULLET_WIDTH;
    }

    /**
     * Get the height of the bullet.
     *
     * @return bullet height
     */
    public int getHeight() {
        return BULLET_HEIGHT;
    }
}