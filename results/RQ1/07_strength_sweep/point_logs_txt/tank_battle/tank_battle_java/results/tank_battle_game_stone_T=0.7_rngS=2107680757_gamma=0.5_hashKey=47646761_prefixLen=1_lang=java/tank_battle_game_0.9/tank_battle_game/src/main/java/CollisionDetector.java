/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     *
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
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
                    // Remove the bullet after collision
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
        // Note: In a real implementation, we'd need to update the game's bullet array
        // This is simplified for this exercise
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, this uses a basic bounding box collision detection.
     *
     * @param entity1 First game entity (tank or bullet)
     * @param entity2 Second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a size
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define collision radius (simplified for this example)
        int collisionRadius = 20;
        
        // Calculate distance between entities
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= collisionRadius * collisionRadius;
    }
}