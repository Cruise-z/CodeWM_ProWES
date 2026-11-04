/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the health of tanks and removes collided bullets.
     * 
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and tanks (enemies and player)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet by setting it to null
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
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet by setting it to null
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Clean up null bullets from the array
        Bullet[] cleanedBullets = new Bullet[0];
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                Bullet[] temp = new Bullet[cleanedBullets.length + 1];
                System.arraycopy(cleanedBullets, 0, temp, 0, cleanedBullets.length);
                temp[cleanedBullets.length] = bullet;
                cleanedBullets = temp;
            }
        }
        // Update the bullets array in game
        game.setBullets(cleanedBullets);
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple point-based collision detection
        // In a more advanced implementation, this could use bounding boxes
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define a simple collision radius
        int collisionRadius = 10;
        
        // Calculate distance squared between entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than or equal to collision radius
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}