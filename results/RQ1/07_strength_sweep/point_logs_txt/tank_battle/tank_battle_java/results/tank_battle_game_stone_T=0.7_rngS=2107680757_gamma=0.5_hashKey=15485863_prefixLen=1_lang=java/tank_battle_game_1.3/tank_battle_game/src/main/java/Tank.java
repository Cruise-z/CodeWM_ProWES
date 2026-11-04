/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_STEP = 10;
    private static final int MAX_HEALTH = 100;
    
    /**
     * Constructor for the Tank class.
     * Initializes the tank with given starting position.
     *
     * @param x the initial x-coordinate of the tank
     * @param y the initial y-coordinate of the tank
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }
    
    /**
     * Moves the tank up by one step.
     */
    public void moveUp() {
        this.y -= MOVE_STEP;
    }
    
    /**
     * Moves the tank down by one step.
     */
    public void moveDown() {
        this.y += MOVE_STEP;
    }
    
    /**
     * Moves the tank left by one step.
     */
    public void moveLeft() {
        this.x -= MOVE_STEP;
    }
    
    /**
     * Moves the tank right by one step.
     */
    public void moveRight() {
        this.x += MOVE_STEP;
    }
    
    /**
     * Moves the tank in the specified direction.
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
     * Fires a bullet from the tank.
     * 
     * @return a new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this might check for cooldown or ammo
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x-coordinate of the tank.
     * 
     * @return the x-coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y-coordinate of the tank.
     * 
     * @return the y-coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return the health value
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
}