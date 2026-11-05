/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and initialization.
 */
public class Bullet {
    /** X coordinate of the bullet's position */
    private int x;
    
    /** Y coordinate of the bullet's position */
    private int y;
    
    /** Direction the bullet is traveling (in degrees) */
    private int direction;
    
    /** Speed of the bullet movement */
    private static final int SPEED = 10;
    
    /** 
     * Constructor that initializes bullet at specified position and direction
     * @param x x-coordinate of the bullet's initial position
     * @param y y-coordinate of the bullet's initial position
     * @param direction direction the bullet is traveling in degrees
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
    
    /** 
     * Moves the bullet forward based on its current direction
     */
    public void move() {
        // Calculate new position based on direction and speed
        double radians = Math.toRadians(direction);
        x += Math.cos(radians) * SPEED;
        y += Math.sin(radians) * SPEED;
    }
    
    /** 
     * Gets the x-coordinate of the bullet's position
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Gets the y-coordinate of the bullet's position
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Gets the direction the bullet is traveling
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
}