/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and removes bullets that go out of bounds.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets are out of bounds and remove them
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple point-based collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This method would typically remove the bullet from the game's bullet array
        // Since we don't have direct access to the array modification methods,
        // we'll leave this as a placeholder for now
        // In a real implementation, this would modify the bullets array in the game
    }
}