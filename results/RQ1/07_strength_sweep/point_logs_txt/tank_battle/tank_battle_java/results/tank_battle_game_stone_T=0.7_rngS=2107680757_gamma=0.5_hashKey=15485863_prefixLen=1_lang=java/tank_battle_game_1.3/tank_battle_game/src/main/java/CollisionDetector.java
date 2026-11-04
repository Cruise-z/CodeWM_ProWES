/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    // Collision detection results
    private boolean[] collisions;
    
    /**
     * Constructor for the CollisionDetector class.
     * Initializes the collision detector.
     */
    public CollisionDetector() {
        // Initialize collisions array - size will be determined by game logic
        this.collisions = new boolean[0];
    }
    
    /**
     * Detects collisions between bullets, enemies, player, and map boundaries.
     * 
     * @param bullets array of active bullets
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Reset collisions array
        collisions = new boolean[bullets.length + enemies.length + 1];
        
        // Check bullet collisions with enemies and player
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                // Check collision with each enemy
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullets[i], enemies[j])) {
                        collisions[i] = true;
                        break;
                    }
                }
                
                // Check collision with player
                if (!collisions[i] && isColliding(bullets[i], player)) {
                    collisions[i] = true;
                }
                
                // Check collision with map boundaries
                if (!collisions[i] && !isWithinBounds(bullets[i], mapBounds)) {
                    collisions[i] = true;
                }
            }
        }
        
        // Check enemy collisions with player
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && isColliding(enemies[i], player)) {
                collisions[bullets.length + i] = true;
            }
        }
        
        // Check player collision with map boundaries
        if (isColliding(player, mapBounds)) {
            collisions[bullets.length + enemies.length] = true;
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple circle collision detection for demonstration
        // In a real implementation, this would be more sophisticated
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate distance between entities
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        
        // Assume collision if distance is less than sum of radii
        // For simplicity, we'll use fixed sizes
        return distance < 20; // Assuming both entities have radius of 10
    }
    
    /**
     * Checks if a game entity is within map boundaries.
     * 
     * @param entity the game entity to check
     * @param bounds the map boundaries
     * @return true if entity is within bounds, false otherwise
     */
    private boolean isWithinBounds(GameEntity entity, Rectangle bounds) {
        int x = entity.getX();
        int y = entity.getY();
        
        return x >= bounds.x && x <= bounds.x + bounds.width &&
               y >= bounds.y && y <= bounds.y + bounds.height;
    }
    
    /**
     * Gets the detected collisions.
     * 
     * @return array indicating which entities have collided
     */
    public boolean[] getCollisions() {
        return collisions;
    }
}

/**
 * Interface for game entities that can be checked for collisions.
 */
interface GameEntity {
    /**
     * Gets the x-coordinate of the entity.
     * 
     * @return x-coordinate
     */
    int getX();
    
    /**
     * Gets the y-coordinate of the entity.
     * 
     * @return y-coordinate
     */
    int getY();
}