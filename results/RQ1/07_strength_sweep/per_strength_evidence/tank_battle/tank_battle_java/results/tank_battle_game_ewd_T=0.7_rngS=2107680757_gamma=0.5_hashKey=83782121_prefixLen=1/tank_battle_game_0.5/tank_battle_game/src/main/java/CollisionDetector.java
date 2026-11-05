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
     * This simple implementation uses a basic distance-based collision check.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple collision detection based on distance
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume collision if distance is less than 10 units (arbitrary threshold)
        return distanceSquared < 100; // 10^2
    }
    
    /**
     * Removes a bullet from the game.
     * This method safely removes a bullet from the game's bullet array.
     *
     * @param game the game instance
     * @param bullet the bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // This is a simplified removal approach
        // In a more robust implementation, we might want to use a more efficient data structure
        Bullet[] currentBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int index = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[index++] = b;
            }
        }
        
        game.setBullets(newBullets);
    }
}