/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int SPEED = 10;
    private static final int RADIUS = 5;

    /**
     * Constructor for Bullet class.
     *
     * @param x initial x position
     * @param y initial y position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet forward in its current direction.
     * In a real implementation, this would include direction vector handling.
     */
    public void move() {
        // Simple movement - move upward (positive y direction)
        y -= SPEED;
    }

    /**
     * Updates the bullet's state.
     * This method could include things like animation updates or boundary checks.
     */
    public void update() {
        // Move the bullet
        move();
    }

    /**
     * Gets the x coordinate of the bullet.
     *
     * @return x position
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the y coordinate of the bullet.
     *
     * @return y position
     */
    public int getY() {
        return y;
    }

    /**
     * Gets the radius of the bullet.
     *
     * @return bullet radius
     */
    public int getRadius() {
        return RADIUS;
    }
}