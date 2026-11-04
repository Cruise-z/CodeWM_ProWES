/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method processes all active bullets and checks for collisions with enemies,
     * the player tank, and map boundaries.
     *
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first entity to check
     * @param entity2 the second entity to check
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 &&
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 30 > entity2.getY();
    }
}