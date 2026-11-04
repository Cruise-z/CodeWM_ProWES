/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game components
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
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
        
        // Check collisions between bullets and map boundaries
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            java.awt.Rectangle bulletBounds = new java.awt.Rectangle(bullet.getX(), bullet.getY(), 5, 5);
            java.awt.Rectangle mapBounds = map.getBoundaries();
            
            if (!mapBounds.contains(bulletBounds)) {
                // Remove bullet if it goes out of bounds
                removeBullet(game, bullet);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using bounding boxes
        java.awt.Rectangle bulletBounds = new java.awt.Rectangle(bullet.getX(), bullet.getY(), 5, 5);
        java.awt.Rectangle tankBounds = new java.awt.Rectangle(tank.getX(), tank.getY(), 30, 30);
        
        return bulletBounds.intersects(tankBounds);
    }
    
    /**
     * Removes a bullet from the game.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // This method would ideally remove the bullet from the bullets array
        // For simplicity in this basic implementation, we'll just set it to null
        // In a full implementation, this would involve more complex array management
        
        Bullet[] bullets = game.getBullets();
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}