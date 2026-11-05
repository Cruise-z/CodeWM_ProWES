/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Movement constants
    private static final int MOVE_STEP = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor initializes a tank with given position and health.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     * @param health initial health value
     */
    public Tank(int x, int y, int health) {
        this.x = x;
        this.y = y;
        this.health = health;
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
     * Fires a bullet from the tank's current position.
     * 
     * @return a new Bullet object fired from this tank
     */
    public Bullet fire() {
        // Create a bullet at the tank's current position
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
     * @return health value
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
        this.health = Math.max(0, Math.min(MAX_HEALTH, health));
    }

    /**
     * Reduces the tank's health by the specified amount.
     * 
     * @param damage damage amount to take
     */
    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }
}