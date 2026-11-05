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
     * Constructor to create a new bullet at specified position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upward by BULLET_SPEED units.
     */
    public void moveUp() {
        this.y -= BULLET_SPEED;
    }

    /**
     * Moves the bullet downward by BULLET_SPEED units.
     */
    public void moveDown() {
        this.y += BULLET_SPEED;
    }

    /**
     * Moves the bullet left by BULLET_SPEED units.
     */
    public void moveLeft() {
        this.x -= BULLET_SPEED;
    }

    /**
     * Moves the bullet right by BULLET_SPEED units.
     */
    public void moveRight() {
        this.x += BULLET_SPEED;
    }

    /**
     * Moves the bullet in the specified direction.
     * 
     * @param direction the direction to move ('U', 'D', 'L', 'R')
     */
    public void move(char direction) {
        switch (direction) {
            case 'U':
                moveUp();
                break;
            case 'D':
                moveDown();
                break;
            case 'L':
                moveLeft();
                break;
            case 'R':
                moveRight();
                break;
            default:
                // Invalid direction - do nothing
                break;
        }
    }

    /**
     * Moves the bullet one step in its current trajectory.
     * This method should be called each frame to update bullet position.
     */
    public void move() {
        // Default movement direction is upward
        moveUp();
    }

    /**
     * Gets the current x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
}