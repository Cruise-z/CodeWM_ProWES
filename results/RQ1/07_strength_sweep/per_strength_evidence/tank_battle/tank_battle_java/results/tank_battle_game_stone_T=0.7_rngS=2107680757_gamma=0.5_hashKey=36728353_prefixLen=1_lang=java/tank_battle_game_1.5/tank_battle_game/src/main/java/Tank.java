/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank properties
    private int x;
    private int y;
    private int health;
    
    // Constants for tank movement
    private static final int MOVE_DISTANCE = 10;
    private static final int MAX_HEALTH = 100;

    /**
     * Constructor to initialize a tank with given position.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = MAX_HEALTH;
    }

    /**
     * Moves the tank up by MOVE_DISTANCE units.
     */
    public void moveUp() {
        this.y -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank down by MOVE_DISTANCE units.
     */
    public void moveDown() {
        this.y += MOVE_DISTANCE;
    }

    /**
     * Moves the tank left by MOVE_DISTANCE units.
     */
    public void moveLeft() {
        this.x -= MOVE_DISTANCE;
    }

    /**
     * Moves the tank right by MOVE_DISTANCE units.
     */
    public void moveRight() {
        this.x += MOVE_DISTANCE;
    }

    /**
     * Makes the tank fire a bullet.
     * 
     * @return a new Bullet object if successful, null otherwise
     */
    public Bullet fire() {
        // In a real implementation, this might check for cooldown or ammo
        return new Bullet(this.x, this.y);
    }

    /**
     * Reduces the tank's health when hit.
     * 
     * @param damage the amount of damage to take
     */
    public void takeDamage(int damage) {
        this.health -= damage;
        if (this.health < 0) {
            this.health = 0;
        }
    }

    /**
     * Checks if the tank is still alive.
     * 
     * @return true if health is greater than 0, false otherwise
     */
    public boolean isAlive() {
        return this.health > 0;
    }

    /**
     * Gets the current x coordinate of the tank.
     * 
     * @return the x coordinate
     */
    public int getX() {
        return this.x;
    }

    /**
     * Gets the current y coordinate of the tank.
     * 
     * @return the y coordinate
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
}