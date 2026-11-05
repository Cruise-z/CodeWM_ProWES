/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all game entities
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
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10); // Reduce player health
                // Remove bullet after collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    // Remove bullet after collision
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet if out of bounds
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity (tank or bullet)
     * @param entity2 Second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection - check if positions are close enough
        int dx = Math.abs(entity1.getX() - entity2.getX());
        int dy = Math.abs(entity1.getY() - entity2.getY());
        // Assume collision radius of 15 units for simplicity
        return dx < 15 && dy < 15;
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity (tank or bullet)
     * @param entity2 Second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Reuse the other method for symmetry
        return isColliding(entity2, entity1);
    }
}