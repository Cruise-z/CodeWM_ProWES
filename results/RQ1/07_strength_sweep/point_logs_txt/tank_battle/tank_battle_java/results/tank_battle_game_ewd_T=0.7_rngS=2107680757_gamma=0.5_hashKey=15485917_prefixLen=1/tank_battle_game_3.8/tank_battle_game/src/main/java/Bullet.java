/**
 * Bullet class represents a bullet entity in the game.
 * This class handles bullet movement mechanics.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Bullet constants
    private static final int SPEED = 5;
    
    /**
     * Constructor for the Bullet class.
     * Initializes a bullet at the specified position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet upwards.
     */
    public void moveUp() {
        this.y -= SPEED;
    }
    
    /**
     * Moves the bullet downwards.
     */
    public void moveDown() {
        this.y += SPEED;
    }
    
    /**
     * Moves the bullet to the left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the bullet to the right.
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
                // Do nothing for invalid direction
                break;
        }
    }
    
    /**
     * Moves the bullet one step forward in its current direction.
     * This method should be called each frame to update the bullet's position.
     */
    public void move() {
        // Default movement direction is up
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