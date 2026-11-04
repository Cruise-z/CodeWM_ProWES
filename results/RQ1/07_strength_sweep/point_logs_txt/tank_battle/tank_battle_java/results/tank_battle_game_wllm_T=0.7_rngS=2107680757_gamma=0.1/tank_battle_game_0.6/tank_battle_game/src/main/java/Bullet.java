/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor initializes a bullet at specified position.
     *
     * @param x X coordinate of bullet's position
     * @param y Y coordinate of bullet's position
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet up by MOVE_DISTANCE units.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the bullet down by MOVE_DISTANCE units.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the bullet left by MOVE_DISTANCE units.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the bullet right by MOVE_DISTANCE units.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Moves the bullet in the specified direction.
     * 
     * @param direction Direction to move ('up', 'down', 'left', 'right')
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
                // Invalid direction, do nothing
                break;
        }
    }

    /**
     * Updates the bullet's position by moving it forward.
     * This method moves the bullet one step in its current direction.
     */
    public void move() {
        // Default movement direction is up
        moveUp();
    }

    /**
     * Gets the current X coordinate of the bullet.
     *
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current Y coordinate of the bullet.
     *
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
}