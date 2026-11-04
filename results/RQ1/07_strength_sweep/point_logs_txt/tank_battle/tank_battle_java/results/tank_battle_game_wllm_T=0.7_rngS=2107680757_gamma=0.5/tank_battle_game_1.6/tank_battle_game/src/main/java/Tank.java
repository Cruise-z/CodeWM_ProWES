/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position coordinates
    private int x;
    private int y;
    
    // Tank's movement speed
    private static final int SPEED = 5;
    
    /**
     * Constructor for Tank class.
     * 
     * @param x Initial x coordinate of the tank
     * @param y Initial y coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100; // Default health
    }
    
    /**
     * Moves the tank up by its speed.
     */
    public void moveUp() {
        this.y -= SPEED;
    }
    
    /**
     * Moves the tank down by its speed.
     */
    public void moveDown() {
        this.y += SPEED;
    }
    
    /**
     * Moves the tank left by its speed.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the tank right by its speed.
     */
    public void moveRight() {
        this.x += SPEED;
    }
    
    /**
     * Moves the tank based on its current direction.
     * This is a simplified movement method for demonstration.
     */
    public void move() {
        // For simplicity, we're not implementing direction tracking
        // In a full implementation, this would check direction and move accordingly
        // For now, we'll just move in a fixed pattern or based on input
        // This method can be expanded to accept direction parameters
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired successfully, null otherwise
     */
    public Bullet fire() {
        // For simplicity, we'll create a bullet at the tank's position
        // In a more complex game, this might depend on direction
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return Health points of the tank
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health New health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Gets the x coordinate of the tank.
     * 
     * @return X coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     * 
     * @return Y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Sets the x coordinate of the tank.
     * 
     * @param x New x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the tank.
     * 
     * @param y New y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}