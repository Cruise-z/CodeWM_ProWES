/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and basic properties.
 */
public class Bullet {
    // Bullet's position coordinates
    private int x;
    private int y;
    
    // Bullet's movement speed
    private static final int SPEED = 10;
    
    /**
     * Constructor for Bullet.
     * Initializes bullet with given starting position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet upward.
     */
    public void moveUp() {
        this.y -= SPEED;
    }
    
    /**
     * Moves the bullet downward.
     */
    public void moveDown() {
        this.y += SPEED;
    }
    
    /**
     * Moves the bullet leftward.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the bullet rightward.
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
     * Moves the bullet one step in its current direction.
     * This method should be called each frame to update bullet position.
     */
    public void move() {
        // For simplicity, we'll assume bullets move upward by default
        // In a more complex implementation, this might be configurable
        moveUp();
    }
    
    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Sets the x coordinate of the bullet.
     * 
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the bullet.
     * 
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}