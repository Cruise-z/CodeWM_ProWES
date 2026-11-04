/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and removes
     * collided entities from the game.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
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
    }
    
    /**
     * Checks if two game entities are colliding.
     * Assumes entities have getX() and getY() methods and
     * that they represent points or small areas.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple distance-based collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define collision radius (can be adjusted)
        int collisionRadius = 15;
        
        // Calculate distance between entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than collision radius
        return distanceSquared < collisionRadius * collisionRadius;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * Adjusts the bullets array to exclude the removed bullet.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This is a simplified removal - in practice, you might want
        // to use a more sophisticated data structure for bullet management
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Create a new array without the bullet at index
            Bullet[] newBullets = new Bullet[bullets.length - 1];
            System.arraycopy(bullets, 0, newBullets, 0, index);
            System.arraycopy(bullets, index + 1, newBullets, index, bullets.length - index - 1);
            game.setBullets(newBullets);
        }
    }
}