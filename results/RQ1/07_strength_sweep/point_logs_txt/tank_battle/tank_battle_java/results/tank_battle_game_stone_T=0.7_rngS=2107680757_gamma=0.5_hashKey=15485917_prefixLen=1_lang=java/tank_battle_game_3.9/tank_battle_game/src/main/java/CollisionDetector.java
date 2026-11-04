/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks/enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(10); // Damage player
                    bullets[i] = null; // Remove bullet
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(10); // Damage enemy
                        bullets[i] = null; // Remove bullet
                        break;
                    }
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            Map.Rectangle boundaries = map.getBoundaries();
            if (bullet.getX() < boundaries.getX() || 
                bullet.getX() + bullet.getWidth() > boundaries.getX() + boundaries.getWidth() ||
                bullet.getY() < boundaries.getY() || 
                bullet.getY() + bullet.getHeight() > boundaries.getY() + boundaries.getHeight()) {
                bullets[i] = null; // Remove bullet if it goes out of bounds
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This method implements simple axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     * This interface is used to ensure consistent access to entity properties
     * needed for collision detection.
     */
    public interface GameEntity {
        int getX();
        int getY();
        int getWidth();
        int getHeight();
    }
}