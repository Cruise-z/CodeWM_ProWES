/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement within the game world.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Movement constants
    private static final int MOVE_STEP = 5;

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
     * Moves the bullet upward by one step.
     */
    public void moveUp() {
        this.y -= MOVE_STEP;
    }

    /**
     * Moves the bullet downward by one step.
     */
    public void moveDown() {
        this.y += MOVE_STEP;
    }

    /**
     * Moves the bullet leftward by one step.
     */
    public void moveLeft() {
        this.x -= MOVE_STEP;
    }

    /**
     * Moves the bullet rightward by one step.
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
     * Moves the bullet one step in its current direction.
     * Default implementation moves upward.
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