/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and position tracking.
 */
public class Bullet {
    // Bullet position and properties
    private int x;
    private int y;
    private int direction;
    private int distanceTraveled;
    
    // Bullet movement parameters
    private static final int SPEED = 10;
    private static final int SIZE = 5;
    
    /**
     * Constructor to initialize a bullet with given position and direction.
     * 
     * @param x initial x-coordinate of the bullet
     * @param y initial y-coordinate of the bullet
     * @param direction direction of bullet movement (in degrees)
     */
    public Bullet(int x, int y, int direction) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.distanceTraveled = 0;
    }
    
    /**
     * Moves the bullet according to its direction and speed.
     */
    public void move() {
        // Calculate new position based on direction and speed
        double radianDirection = Math.toRadians(direction);
        x += (int)(SPEED * Math.cos(radianDirection));
        y += (int)(SPEED * Math.sin(radianDirection));
        distanceTraveled += SPEED;
    }
    
    /**
     * Gets the current x-coordinate of the bullet.
     * 
     * @return x-coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the current y-coordinate of the bullet.
     * 
     * @return y-coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the distance traveled by the bullet.
     * 
     * @return distance traveled
     */
    public int getDistanceTraveled() {
        return distanceTraveled;
    }
}