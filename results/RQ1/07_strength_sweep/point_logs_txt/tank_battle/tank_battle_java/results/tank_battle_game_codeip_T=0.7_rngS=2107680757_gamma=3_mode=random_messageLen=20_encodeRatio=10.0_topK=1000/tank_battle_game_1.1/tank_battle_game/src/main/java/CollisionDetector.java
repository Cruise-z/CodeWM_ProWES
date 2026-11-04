/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for bullet-tank collisions and updates game state accordingly.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle player hit
                player.takeDamage(10); // Assuming 10 damage per hit
                // Remove the bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.takeDamage(10); // Assuming 10 damage per hit
                    // Remove the bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and some size
        // For simplicity, we'll assume a fixed size for collision detection
        final int COLLISION_RADIUS = 15;
        
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        int radiusSum = COLLISION_RADIUS + COLLISION_RADIUS;
        
        return distanceSquared <= radiusSum * radiusSum;
    }
}

/**
 * Interface for game entities that can be involved in collision detection.
 */
interface GameEntity {
    /**
     * Gets the x coordinate of the entity.
     *
     * @return x coordinate
     */
    int getX();
    
    /**
     * Gets the y coordinate of the entity.
     *
     * @return y coordinate
     */
    int getY();
}