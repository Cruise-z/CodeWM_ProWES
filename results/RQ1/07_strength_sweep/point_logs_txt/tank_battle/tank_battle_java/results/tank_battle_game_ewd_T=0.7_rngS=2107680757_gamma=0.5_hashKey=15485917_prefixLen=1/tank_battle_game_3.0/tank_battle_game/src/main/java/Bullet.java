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
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param direction angle in degrees indicating travel direction
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
    }
    
    /** 
     * Move the bullet forward based on its current direction
     */
    public void move() {
        // Calculate new position based on direction and speed
        double radians = Math.toRadians(direction);
        x += Math.cos(radians) * SPEED;
        y += Math.sin(radians) * SPEED;
    }
    
    /** 
     * Get the x coordinate of the bullet
     * 
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /** 
     * Get the y coordinate of the bullet
     * 
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /** 
     * Get the direction the bullet is traveling
     * 
     * @return direction in degrees
     */
    public int getDirection() {
        return direction;
    }
}