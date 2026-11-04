/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.takeDamage(10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
            
            // Check collision with map boundaries
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple circle collision detection
        int distanceX = entity1.getX() - entity2.getX();
        int distanceY = entity1.getY() - entity2.getY();
        int distanceSquared = distanceX * distanceX + distanceY * distanceY;
        
        // Assume both entities have a radius of 10 for collision detection
        int radiusSum = 10 + 10;
        int radiusSumSquared = radiusSum * radiusSum;
        
        return distanceSquared <= radiusSumSquared;
    }
}