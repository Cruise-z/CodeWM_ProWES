/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    // Collision detection results storage
    private boolean[] collisions;
    
    /**
     * Default constructor for CollisionDetector.
     */
    public CollisionDetector() {
        // Initialize collision array with default size
        this.collisions = new boolean[0];
    }
    
    /**
     * Detects collisions between bullets, enemies, player tank, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Reset collisions array
        this.collisions = new boolean[bullets.length];
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check bullet against map boundaries
                if (!isWithinBounds(bullets[i], mapBounds)) {
                    this.collisions[i] = true;
                    continue;
                }
                
                // Check bullet against player tank
                if (isColliding(bullets[i], player)) {
                    this.collisions[i] = true;
                    continue;
                }
                
                // Check bullet against enemies
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullets[i], enemy)) {
                        this.collisions[i] = true;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param bounds the map boundaries
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Rectangle bounds) {
        return bullet.getX() >= bounds.x && 
               bullet.getX() <= bounds.x + bounds.width &&
               bullet.getY() >= bounds.y && 
               bullet.getY() <= bounds.y + bounds.height;
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param bullet the bullet entity
     * @param tank the tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet is near tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define a simple collision radius
        int collisionRadius = 15;
        
        // Calculate distance between bullet and tank center
        int dx = Math.abs(bulletX - tankX);
        int dy = Math.abs(bulletY - tankY);
        
        // Simple distance check
        return dx < collisionRadius && dy < collisionRadius;
    }
    
    /**
     * Gets the collision status array.
     * 
     * @return array indicating which bullets have collided
     */
    public boolean[] getCollisions() {
        return this.collisions;
    }
}