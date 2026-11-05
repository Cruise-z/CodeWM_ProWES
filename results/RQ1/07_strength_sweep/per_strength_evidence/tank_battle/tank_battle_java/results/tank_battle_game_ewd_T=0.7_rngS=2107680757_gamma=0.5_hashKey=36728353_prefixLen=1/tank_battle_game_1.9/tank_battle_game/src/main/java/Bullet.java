/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Constants
    private static final int MOVE_DISTANCE = 5;

    /**
     * Constructor initializes a bullet with specified position.
     * 
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }

    /**
     * Moves the bullet upwards by the move distance.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the bullet downwards by the move distance.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the bullet leftwards by the move distance.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the bullet rightwards by the move distance.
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
                // Do nothing for invalid directions
                break;
        }
    }

    /**
     * Moves the bullet by updating its position.
     * This method can be extended to include boundary checking or other movement logic.
     */
    public void move() {
        // Default implementation does nothing
        // Movement logic can be implemented here or through directional methods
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
     * Sets the x coordinate of the bullet.
     * 
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * Gets the current y coordinate of the bullet.
     * 
     * @return the y coordinate
     */
    public int getY() {
        return y;
    }

    /**
     * Sets the y coordinate of the bullet.
     * 
     * @param y the new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}