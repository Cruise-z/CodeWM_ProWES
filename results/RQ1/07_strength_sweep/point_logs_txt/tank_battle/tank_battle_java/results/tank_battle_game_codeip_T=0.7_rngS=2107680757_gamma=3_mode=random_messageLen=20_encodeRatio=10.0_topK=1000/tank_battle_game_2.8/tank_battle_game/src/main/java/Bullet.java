/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int BULLET_SPEED = 10;

    /**
     * Constructor initializes a bullet with given position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upward by BULLET_SPEED.
     */
    public void moveUp() {
        this.y -= BULLET_SPEED;
    }

    /**
     * Moves the bullet downward by BULLET_SPEED.
     */
    public void moveDown() {
        this.y += BULLET_SPEED;
    }

    /**
     * Moves the bullet left by BULLET_SPEED.
     */
    public void moveLeft() {
        this.x -= BULLET_SPEED;
    }

    /**
     * Moves the bullet right by BULLET_SPEED.
     */
    public void moveRight() {
        this.x += BULLET_SPEED;
    }

    /**
     * Moves the bullet based on its current trajectory.
     * This is a simplified movement method for demonstration.
     * In a real game, this would be controlled by direction and speed.
     */
    public void move() {
        // Simple upward movement for demonstration
        moveUp();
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
}