/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet properties
    private int x;
    private int y;
    
    // Constants for bullet movement
    private static final int BULLET_SPEED = 5;
    private static final int BULLET_SIZE = 5;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet upwards by BULLET_SPEED.
     */
    public void moveUp() {
        this.y -= BULLET_SPEED;
    }
    
    /**
     * Moves the bullet downwards by BULLET_SPEED.
     */
    public void moveDown() {
        this.y += BULLET_SPEED;
    }
    
    /**
     * Moves the bullet leftwards by BULLET_SPEED.
     */
    public void moveLeft() {
        this.x -= BULLET_SPEED;
    }
    
    /**
     * Moves the bullet rightwards by BULLET_SPEED.
     */
    public void moveRight() {
        this.x += BULLET_SPEED;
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
     * Updates the bullet's position.
     * In a more complex implementation, this might handle multiple directions
     * or different movement patterns.
     */
    public void move() {
        // For now, we'll assume bullets move upward
        // In a real game, this could be configurable or based on tank orientation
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
    
    /**
     * Gets the size of the bullet.
     * 
     * @return bullet size
     */
    public int getSize() {
        return BULLET_SIZE;
    }
}