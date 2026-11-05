/**
 * Bullet class represents a bullet entity in the game.
 * It handles bullet movement and lifecycle management.
 */
public class Bullet {
    // Bullet position
    private int x;
    private int y;
    
    // Bullet velocity
    private int velocityX;
    
    // Bullet dimensions
    private static final int WIDTH = 10;
    private static final int HEIGHT = 5;
    
    /**
     * Constructor for Bullet class.
     * Initializes bullet at specified position with default velocity.
     *
     * @param x initial x coordinate
     * @param y initial y coordinate
     */
    public Bullet(int x, int y) {
        this.x = x;
        this.y = y;
        this.velocityX = 10; // Bullet moves to the right by default
    }
    
    /**
     * Moves the bullet to a new position based on its velocity.
     * This method updates the bullet's x coordinate.
     */
    public void move() {
        // Update bullet position based on velocity
        x += velocityX;
    }
    
    /**
     * Gets the bullet's current x coordinate.
     *
     * @return x coordinate
     */
    public int getX() {
        return x;
    }
    
    /**
     * Gets the bullet's current y coordinate.
     *
     * @return y coordinate
     */
    public int getY() {
        return y;
    }
    
    /**
     * Gets the bullet's width.
     *
     * @return bullet width
     */
    public int getWidth() {
        return WIDTH;
    }
    
    /**
     * Gets the bullet's height.
     *
     * @return bullet height
     */
    public int getHeight() {
        return HEIGHT;
    }
    
    /**
     * Checks if the bullet has moved off-screen.
     * 
     * @param map the game map to check boundaries against
     * @return true if bullet is off-screen, false otherwise
     */
    public boolean isOffScreen(Map map) {
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if bullet is outside map boundaries
        return x < boundaries.x || 
               x > boundaries.x + boundaries.width ||
               y < boundaries.y || 
               y > boundaries.y + boundaries.height;
    }
}