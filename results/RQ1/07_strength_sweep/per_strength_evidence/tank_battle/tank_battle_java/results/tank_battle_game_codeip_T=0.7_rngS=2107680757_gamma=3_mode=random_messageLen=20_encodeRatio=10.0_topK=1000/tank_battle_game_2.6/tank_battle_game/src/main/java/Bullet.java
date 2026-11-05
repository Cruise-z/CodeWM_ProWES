/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int MOVE_STEP = 5;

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
     * Moves the bullet upwards by one step.
     */
    public void moveUp() {
        this.y -= MOVE_STEP;
    }

    /**
     * Moves the bullet downwards by one step.
     */
    public void moveDown() {
        this.y += MOVE_STEP;
    }

    /**
     * Moves the bullet leftwards by one step.
     */
    public void moveLeft() {
        this.x -= MOVE_STEP;
    }

    /**
     * Moves the bullet rightwards by one step.
     */
    public void moveRight() {
        this.x += MOVE_STEP;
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
        }
    }

    /**
     * Moves the bullet by a specified amount in x and y directions.
     * 
     * @param deltaX change in x coordinate
     * @param deltaY change in y coordinate
     */
    public void moveBy(int deltaX, int deltaY) {
        this.x += deltaX;
        this.y += deltaY;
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

    /**
     * Sets the x coordinate of the bullet.
     * 
     * @param x the new x coordinate
     */
    public void setX(int x) {
        this.x = x;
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