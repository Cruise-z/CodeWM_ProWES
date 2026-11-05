/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int MOVE_STEP = 20;
    
    /**
     * Constructor for the Bullet class.
     * Initializes the bullet with given starting position.
     *
     * @param x the initial x-coordinate of the bullet
     * @param y the initial y-coordinate of the bullet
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
     * Moves the bullet left by one step.
     */
    public void moveLeft() {
        this.x -= MOVE_STEP;
    }
    
    /**
     * Moves the bullet right by one step.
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
     * Moves the bullet one step forward (default direction is up).
     */
    public void move() {
        moveUp();
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
}