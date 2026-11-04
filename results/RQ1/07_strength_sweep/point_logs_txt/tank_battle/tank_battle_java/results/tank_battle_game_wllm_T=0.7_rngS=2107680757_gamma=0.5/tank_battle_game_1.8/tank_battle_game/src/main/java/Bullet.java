/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet's position coordinates
    private int x;
    private int y;
    
    // Bullet's movement speed
    private static final int SPEED = 10;
    
    /**
     * Constructor for Bullet class.
     * 
     * @param x Initial x coordinate of the bullet
     * @param y Initial y coordinate of the bullet
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    /**
     * Moves the bullet upwards by its speed.
     */
    public void moveUp() {
        this.y -= SPEED;
    }
    
    /**
     * Moves the bullet downwards by its speed.
     */
    public void moveDown() {
        this.y += SPEED;
    }
    
    /**
     * Moves the bullet leftwards by its speed.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the bullet rightwards by its speed.
     */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /**
     * Moves the bullet based on its current direction.
     * This is a simplified movement method for demonstration.
     * In a full implementation, this would depend on bullet's direction.
     */
    public void move() {
        // For simplicity, we're moving the bullet upwards
        // In a full implementation, this would check direction and move accordingly
        this.y -= SPEED;
    }
    
    /**
     * Gets the x coordinate of the bullet.
     * 
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the bullet.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Sets the x coordinate of the bullet.
     * 
     * @param x New x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the bullet.
     * 
     * @param y New y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}