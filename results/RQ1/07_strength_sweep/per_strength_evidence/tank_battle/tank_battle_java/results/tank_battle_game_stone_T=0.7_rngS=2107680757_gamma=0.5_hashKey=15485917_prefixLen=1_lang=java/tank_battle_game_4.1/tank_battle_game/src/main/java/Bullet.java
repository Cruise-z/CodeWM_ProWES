/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int WIDTH = 5;
    private static final int HEIGHT = 5;

    /**
     * Constructor for the Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Move the bullet forward.
     * This method updates the bullet's position based on its speed.
     */
    public void move() {
        // Example movement logic - moves upward (negative y direction)
        this.y -= SPEED;
    }

    /**
     * Get the bullet's x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Get the bullet's y coordinate.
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
        return WIDTH;
    }

    /**
     * Get the bullet's height.
     *
     * @return bullet height
     */
    public int getHeight() {
        return HEIGHT;
    }
}