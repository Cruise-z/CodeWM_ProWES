/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing capabilities.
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
     * Constructor for Tank.
     * Initializes tank with given starting position.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank up.
     */
    public void moveUp() {
        this.y -= SPEED;
    }
    
    /**
     * Moves the tank down.
     */
    public void moveDown() {
        this.y += SPEED;
    }
    
    /**
     * Moves the tank left.
     */
    public void moveLeft() {
        this.x -= SPEED;
    }
    
    /**
     * Moves the tank right.
     */
    public void moveRight() {
        this.x += SPEED;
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
                // Invalid direction, do nothing
                break;
        }
    }
    
    /**
     * Makes the tank fire a bullet.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // In a more complex implementation, this might check for cooldown or ammo
        // For now, we'll assume the tank can always fire
        return new Bullet(this.x, this.y);
    }
    
    /**
     * Gets the current health of the tank.
     * 
     * @return current health points
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the health of the tank.
     * 
     * @param health new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Gets the x coordinate of the tank.
     * 
     * @return x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the y coordinate of the tank.
     * 
     * @return y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Sets the x coordinate of the tank.
     * 
     * @param x new x coordinate
     */
    public void setX(int x) {
        this.x = x;
    }
    
    /**
     * Sets the y coordinate of the tank.
     * 
     * @param y new y coordinate
     */
    public void setY(int y) {
        this.y = y;
    }
}