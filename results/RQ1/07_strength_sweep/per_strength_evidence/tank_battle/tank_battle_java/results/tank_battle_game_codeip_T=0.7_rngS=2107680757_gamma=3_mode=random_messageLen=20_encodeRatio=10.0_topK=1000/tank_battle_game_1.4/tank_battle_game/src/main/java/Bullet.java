/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int MOVE_DISTANCE = 15;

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
     * Move the bullet upwards by the move distance.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Move the bullet downwards by the move distance.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Move the bullet to the left by the move distance.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Move the bullet to the right by the move distance.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Generic move method that moves the bullet in the specified direction.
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
                // Do nothing for invalid directions
                break;
        }
    }

    /**
     * Move the bullet one step forward (default direction is up).
     */
    public void move() {
        moveUp();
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
}