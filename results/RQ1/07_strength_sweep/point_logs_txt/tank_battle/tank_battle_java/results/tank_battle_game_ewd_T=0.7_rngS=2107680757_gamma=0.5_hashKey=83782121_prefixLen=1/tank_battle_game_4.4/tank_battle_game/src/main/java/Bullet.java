/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet dimensions
    private static final int WIDTH = 10;
    private static final int HEIGHT = 10;
    
    // Movement speed
    private static final int SPEED = 10;

    /**
     * Constructor initializes a bullet at the specified position.
     *
     * @param x the x coordinate of the bullet's position
     * @param y the y coordinate of the bullet's position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward in its current direction.
     */
    public void move() {
        // Move bullet to the right
        x += SPEED;
    }

    /**
     * Gets the x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the width of the bullet.
     *
     * @return the width
     */
    public int getWidth() {
        return WIDTH;
    }

    /**
     * Gets the height of the bullet.
     *
     * @return the height
     */
    public int getHeight() {
        return HEIGHT;
    }
}