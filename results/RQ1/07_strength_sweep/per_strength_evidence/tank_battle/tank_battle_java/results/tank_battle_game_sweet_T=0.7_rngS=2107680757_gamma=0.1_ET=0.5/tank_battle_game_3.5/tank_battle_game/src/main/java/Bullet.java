/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private int velocityX;
    private int velocityY;
    private static final int BULLET_SPEED = 10;
    private boolean active;

    /**
     * Constructor initializes a bullet with specified position and velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param velocityX horizontal velocity
     * @param velocityY vertical velocity
     */
    public Bullet(int x, int y, int velocityX, int velocityY) {
        this.x = x;
        this.y = y;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.active = true;
    }

    /**
     * Updates the bullet's position based on its velocity.
     * This method should be called each frame to move the bullet.
     */
    public void move() {
        x += velocityX;
        y += velocityY;
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Checks if the bullet is still active (not destroyed).
     *
     * @return true if the bullet is active, false otherwise
     */
    public boolean isActive() {
        return active;
    }

    /**
     * Marks the bullet as inactive (destroyed).
     * This is typically called when the bullet hits something or goes off-screen.
     */
    public void deactivate() {
        this.active = false;
    }
}