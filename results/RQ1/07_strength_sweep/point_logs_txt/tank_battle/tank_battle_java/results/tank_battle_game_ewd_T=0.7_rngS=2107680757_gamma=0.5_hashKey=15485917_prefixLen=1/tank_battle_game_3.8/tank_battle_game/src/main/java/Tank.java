/**
 * Tank class represents a tank entity in the game.
 * This class handles tank movement and firing mechanics.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Tank constants
    private static final int DEFAULT_HEALTH = 100;
    private static final int MOVE_DISTANCE = 10;
    
    /**
     * Constructor for the Tank class.
     * Initializes a tank at the specified position with default health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = DEFAULT_HEALTH;
    }
    
    /**
     * Moves the tank up by the defined move distance.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank down by the defined move distance.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank left by the defined move distance.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }
    
    /**
     * Moves the tank right by the defined move distance.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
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
            default:
                // Do nothing for invalid direction
                break;
        }
    }
    
    /**
     * Fires a bullet from the tank's current position.
     * 
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return health points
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