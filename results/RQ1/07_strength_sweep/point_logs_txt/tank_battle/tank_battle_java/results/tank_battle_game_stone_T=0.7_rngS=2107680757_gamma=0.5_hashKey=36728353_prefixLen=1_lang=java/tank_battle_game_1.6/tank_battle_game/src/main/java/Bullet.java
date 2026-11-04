/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int BULLET_SPEED = 5;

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
     * Moves the bullet leftward by BULLET_SPEED units.
     */
    public void moveLeft() {
        this.x -= BULLET_SPEED;
    }

    /**
     * Moves the bullet rightward by BULLET_SPEED units.
     */
    public void moveRight() {
        this.x += BULLET_SPEED;
    }

    /**
     * Moves the bullet in the specified direction.
     * 
     * @param direction the direction to move ('up', 'down', 'left', 'right')
     */
    public void move(String direction) {
        switch (direction.toLowerCase()) {
            case "up":
                moveUp();
                break;
            case "down":
                moveDown();
                break;
            case "left":
                moveLeft();
                break;
            case "right":
                moveRight();
                break;
            default:
                throw new IllegalArgumentException("Invalid direction: " + direction);
        }
    }

    /**
     * Moves the bullet one step forward in its current trajectory.
     * This is a simplified version that moves upward.
     */
    public void move() {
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