/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when collisions occur
 * and triggers appropriate responses.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the game instance containing all entities to check
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, bullet);
                    break;
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                removeBullet(game, bullet);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple point-based collision detection.
     *
     * @param entity1 the first entity to check
     * @param entity2 the second entity to check
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Removes a bullet from the game.
     * This method updates the bullets array in the game to exclude the specified bullet.
     *
     * @param game the game instance containing the bullets
     * @param bulletToRemove the bullet to remove
     */
    private void removeBullet(Game game, Bullet bulletToRemove) {
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet != bulletToRemove) {
                newBullets[newIndex++] = bullet;
            }
        }
        
        game.setBullets(newBullets);
    }
}