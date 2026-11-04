/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    // Collision detection constants
    private static final int COLLISION_THRESHOLD = 20;
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between bullets and tanks, as well as
     * bullets going out of bounds.
     * 
     * @param bullets Array of active bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     * @param map The game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet from array (mark as null)
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision with player
                // For simplicity, we'll just remove the bullet
                bullets[i] = null;
                // In a real game, we'd reduce player health here
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    // For simplicity, we'll just remove the bullet
                    bullets[i] = null;
                    // In a real game, we'd reduce enemy health here
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding based on their positions.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Calculate distance between entities
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with collision threshold squared (avoiding sqrt calculation)
        return distanceSquared <= COLLISION_THRESHOLD * COLLISION_THRESHOLD;
    }
    
    /**
     * Interface for game entities that can be checked for collisions.
     * This interface is used to make collision detection generic.
     */
    public interface GameEntity {
        int getX();
        int getY();
    }
}