/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    // Collision detection results storage
    private boolean[] collisions;
    
    /**
     * Default constructor for CollisionDetector.
     * Initializes the collision detection system.
     */
    public CollisionDetector() {
        // Initialize collision array to track detected collisions
        this.collisions = new boolean[0];
    }
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player player tank
     * @param map game map boundaries
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Reset collisions array
        this.collisions = new boolean[bullets.length];
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check if bullet hits map boundary
                if (isOutOfBounds(bullets[i], mapBounds)) {
                    this.collisions[i] = true;
                    continue;
                }
                
                // Check if bullet hits player tank
                if (isColliding(bullets[i], player)) {
                    this.collisions[i] = true;
                    player.setHealth(player.getHealth() - 10); // Reduce player health
                    continue;
                }
                
                // Check if bullet hits any enemy tank
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullets[i], enemy)) {
                        this.collisions[i] = true;
                        enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is out of map bounds.
     * 
     * @param bullet the bullet to check
     * @param mapBounds the boundaries of the map
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Rectangle mapBounds) {
        return bullet.getX() < mapBounds.x || 
               bullet.getX() > mapBounds.x + mapBounds.width ||
               bullet.getY() < mapBounds.y || 
               bullet.getY() > mapBounds.y + mapBounds.height;
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 && // Assuming 30px width/height for simplicity
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 30 > entity2.getY();
    }
    
    /**
     * Gets the array of collision flags indicating which bullets have collided.
     * 
     * @return array of collision flags
     */
    public boolean[] getCollisions() {
        return this.collisions;
    }
}