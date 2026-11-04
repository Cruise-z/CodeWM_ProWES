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
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upward by MOVE_DISTANCE units.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the bullet downward by MOVE_DISTANCE units.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the bullet leftward by MOVE_DISTANCE units.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the bullet rightward by MOVE_DISTANCE units.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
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
                // Do nothing for invalid direction
                break;
        }
    }

    /**
     * Moves the bullet to a new position.
     *
     * @param x new x coordinate
     * @param y new y coordinate
     */
    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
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