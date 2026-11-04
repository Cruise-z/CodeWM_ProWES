/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player tank
                player.takeDamage();
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle collision with enemy tank
                    enemy.takeDamage();
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple collision detection based on distance
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both entities have a radius of 10 for collision detection
        int collisionRadius = 10;
        int collisionDistanceSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionDistanceSquared;
    }
    
    /**
     * Interface for game entities that can participate in collision detection.
     */
    private interface GameEntity {
        int getX();
        int getY();
    }
}