/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates game state accordingly.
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
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove the bullet
                game.removeBullet(bullet);
                
                // Check if player is destroyed
                if (player.getHealth() <= 0) {
                    // Game over logic would go here
                    game.setRunning(false);
                }
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove the bullet
                    game.removeBullet(bullet);
                    
                    // Check if enemy is destroyed
                    if (enemy.getHealth() <= 0) {
                        // Remove enemy from game
                        // Note: This would require more sophisticated enemy management
                        // For now, we'll just mark it as null
                        // In a real implementation, we'd need to remove it from the array
                    }
                    break; // Break since bullet is destroyed
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (int i = bullets.length - 1; i >= 0; i--) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                Rectangle boundaries = map.getBoundaries();
                if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                    // Remove bullet if out of bounds
                    game.removeBullet(bullet);
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple rectangular collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a fixed size (e.g., 20x20)
        int size1 = 20;
        int size2 = 20;
        
        return (x1 < x2 + size2 && x1 + size1 > x2 && 
                y1 < y2 + size2 && y1 + size1 > y2);
    }
}