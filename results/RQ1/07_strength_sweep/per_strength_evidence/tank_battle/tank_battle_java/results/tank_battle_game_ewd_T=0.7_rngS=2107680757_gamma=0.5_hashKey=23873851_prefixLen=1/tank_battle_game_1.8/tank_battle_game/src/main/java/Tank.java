/**
 * Tank class represents a tank entity in the game.
 * It handles tank movement and firing behavior.
 */
public class Tank {
    // Tank's health points
    private int health;
    
    // Tank's position
    private int x;
    private int y;
    
    // Tank's direction (in degrees)
    private int direction;
    
    // Tank's speed
    private static final int SPEED = 5;
    
    /**
     * Constructor for Tank.
     * 
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Tank(int x, int y) {
        this.x = x;
        this.y = y;
        this.health = 100;
        this.direction = 0; // Facing right by default
    }
    
    /**
     * Moves the tank in its current direction.
     */
    public void move() {
        // Simple movement logic - in a real implementation,
        // this would involve more complex physics or pathfinding
        switch (direction) {
            case 0: // Right
                x += SPEED;
                break;
            case 90: // Up
                y -= SPEED;
                break;
            case 180: // Left
                x -= SPEED;
                break;
            case 270: // Down
                y += SPEED;
                break;
        }
    }
    
    /**
     * Fires a bullet from the tank.
     * 
     * @return Bullet object if fired, null otherwise
     */
    public Bullet fire() {
        // In a more complex implementation, this might check
        // ammo, cooldown, etc. For now, just create a bullet
        // at the tank's position in its current direction
        return new Bullet(x, y, direction);
    }
    
    // Getters
    public int getHealth() {
        return health;
    }
    
    public int getX() {
        return x;
    }
    
    public int getY() {
        return y;
    }
    
    public int getDirection() {
        return direction;
    }
    
    // Setters
    public void setHealth(int health) {
        this.health = health;
    }
    
    public void setX(int x) {
        this.x = x;
    }
    
    public void setY(int y) {
        this.y = y;
    }
    
    public void setDirection(int direction) {
        this.direction = direction;
    }
}