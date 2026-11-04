/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    /** The health of the tank */
    private int health;
    
    /** The x coordinate of the tank */
    private int x;
    
    /** The y coordinate of the tank */
    private int y;
    
    /** The width of the tank */
    private static final int WIDTH = 50;
    
    /** The height of the tank */
    private static final int HEIGHT = 50;
    
    /** The speed at which the tank moves */
    private static final int SPEED = 5;
    
    /**
     * Constructor for Tank.
     * Initializes the tank with given coordinates.
     *
     * @param x the initial x coordinate
     * @param y the initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
    }
    
    /**
     * Moves the tank in the current direction.
     * This implementation moves the tank up.
     */
    public void move() {
        this.y -= SPEED;
    }
    
    /**
     * Makes the tank fire bullets.
     * Returns an array of bullets fired.
     *
     * @return an array of bullets fired by the tank
     */
    public Bullet[] fire() {
        // Create a single bullet at the tank's position
        Bullet bullet = new Bullet(this.x + WIDTH / 2, this.y);
        return new Bullet[]{bullet};
    }
    
    /**
     * Gets the tank's health.
     *
     * @return the tank's health
     */
    public int getHealth() {
        return this.health;
    }
    
    /**
     * Sets the tank's health.
     *
     * @param health the new health value
     */
    public void setHealth(int health) {
        this.health = health;
    }
    
    /**
     * Gets the tank's x coordinate.
     *
     * @return the tank's x coordinate
     */
    public int getX() {
        return this.x;
    }
    
    /**
     * Gets the tank's y coordinate.
     *
     * @return the tank's y coordinate
     */
    public int getY() {
        return this.y;
    }
    
    /**
     * Gets the tank's width.
     *
     * @return the tank's width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the tank's height.
     *
     * @return the tank's height
     */
    public int getHeight() {
        return HEIGHT;
    }
}