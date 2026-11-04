/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int BULLET_SPEED = 5;

    /**
     * Constructor initializes a bullet with given coordinates.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upwards by BULLET_SPEED units.
     */
    public void moveUp() {
        this.y -= BULLET_SPEED;
    }

    /**
     * Moves the bullet downwards by BULLET_SPEED units.
     */
    public void moveDown() {
        this.y += BULLET_SPEED;
    }

    /**
     * Moves the bullet to the left by BULLET_SPEED units.
     */
    public void moveLeft() {
        this.x -= BULLET_SPEED;
    }

    /**
     * Moves the bullet to the right by BULLET_SPEED units.
     */
    public void moveRight() {
        this.x += BULLET_SPEED;
    }

    /**
     * Moves the bullet in the direction it was fired.
     * This is a generic move method that can be extended
     * to support different movement patterns if needed.
     */
    public void move() {
        // For now, we'll assume bullets move upward
        // In a real implementation, this could be configurable
        moveUp();
    }

    /**
     * Gets the current x coordinate of the bullet.
     *
     * @return the x coordinate
     */
    public int getX() {
        return x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     *
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }
}