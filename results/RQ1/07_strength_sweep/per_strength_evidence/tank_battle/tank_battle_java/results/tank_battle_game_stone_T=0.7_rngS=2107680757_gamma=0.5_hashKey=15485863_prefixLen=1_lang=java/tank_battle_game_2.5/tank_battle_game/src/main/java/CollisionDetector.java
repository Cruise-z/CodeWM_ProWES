/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and removes expired bullets.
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
            if (bullet == null || bullet.isExpired()) {
                continue;
            }
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullet.setExpired(true);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && checkCollision(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullet.setExpired(true);
                    break;
                }
            }
        }
        
        // Remove expired bullets
        game.removeExpiredBullets();
    }
    
    /**
     * Checks if two game entities collide.
     * Uses axis-aligned bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities collide, false otherwise
     */
    private boolean checkCollision(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}