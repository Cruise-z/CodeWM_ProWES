/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    
    // Tank properties
    private int x;
    private int y;
    private int health;
    private int directionX;
    private int directionY;
    
    /**
     * Constructor for the Tank class.
     * 
     * @param x Initial x coordinate
     * @param y Initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
        this.directionX = 0;
        this.directionY = 0;
    }
    
    /**
     * Moves the tank based on its current direction.
     */
    public void move() {
        x += directionX;
        y += directionY;
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return The fired bullet, or null if unable to fire
     */
    public Bullet fire() {
        // Simple implementation - bullet fires in the direction the tank is facing
        return new Bullet(x, y, directionX, directionY);
    }
    
    /**
     * Sets the direction the tank is facing.
     * 
     * @param dx X component of direction vector
     * @param dy Y component of direction vector
     */
    public void setDirection(int dx, int dy) {
        this.directionX = dx;
        this.directionY = dy;
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return Health value
     */
    public int getHealth() {
        return health;
    }
    
    /**
     * Reduces the tank's health.
     * 
     * @param damage Amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
    }
}