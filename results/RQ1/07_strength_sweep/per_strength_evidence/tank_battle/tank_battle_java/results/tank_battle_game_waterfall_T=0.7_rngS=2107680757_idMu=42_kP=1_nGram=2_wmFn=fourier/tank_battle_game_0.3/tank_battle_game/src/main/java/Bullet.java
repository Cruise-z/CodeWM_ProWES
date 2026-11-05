/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int SPEED = 10;

    /**
     * Constructor to initialize a bullet with specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upward by its speed.
     */
    public void moveUp() {
        this.y -= SPEED;
    }

    /**
     * Moves the bullet downward by its speed.
     */
    public void moveDown() {
        this.y += SPEED;
    }

    /**
     * Moves the bullet leftward by its speed.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }

    /**
     * Moves the bullet rightward by its speed.
     */
    public void moveRight() {
        this.x += SPEED;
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
                // Invalid direction, do nothing
                break;
        }
    }

    /**
     * Moves the bullet based on current coordinates.
     * This method can be extended to include boundary checking or other logic.
     */
    public void move() {
        // Placeholder for more complex movement logic
        // Currently just moves in a fixed pattern or can be overridden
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