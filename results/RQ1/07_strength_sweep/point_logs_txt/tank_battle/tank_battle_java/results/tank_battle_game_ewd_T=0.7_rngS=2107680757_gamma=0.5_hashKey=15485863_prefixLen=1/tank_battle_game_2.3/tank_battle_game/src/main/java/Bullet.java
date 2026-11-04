/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet speed
    private static final int SPEED = 10;
    
    /**
     * Constructor to initialize a bullet with given position.
     * 
     * @param x initial x-coordinate of the bullet
     * @param y initial y-coordinate of the bullet
     * @param speed speed of the bullet
     */
    public Bullet(int x, int y, int speed) {
        this.x = x;
        this.y = y;
        // Note: speed parameter is included for potential future extensions
        // Currently, we use a constant speed defined in the class
    }
    
    /**
     * Moves the bullet forward.
     * In this simplified implementation, we move the bullet to the right.
     */
    public void move() {
        // Move the bullet to the right
        this.x += SPEED;
    }
    
    // Getters for bullet properties
    
    /**
     * Gets the x-coordinate of the bullet.
     * 
     * @return x-coordinate of the bullet
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the y-coordinate of the bullet.
     * 
     * @return y-coordinate of the bullet
     */
    public int getY() {
        return y;
    }
}