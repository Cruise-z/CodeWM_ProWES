/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet
                bullets[i] = null;
                
                // Check if player is destroyed
                if (player.getHealth() <= 0) {
                    // Game over logic would go here
                    game.setRunning(false);
                }
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet hits enemy
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet
                    bullets[i] = null;
                    
                    // Check if enemy is destroyed
                    if (enemy.getHealth() <= 0) {
                        // Remove enemy from array
                        enemies[j] = null;
                    }
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This method assumes simple rectangular collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple collision detection: check if bullet is within tank bounds
        // Assuming tank has a size of 30x30 pixels for collision detection
        int tankX = entity2.getX();
        int tankY = entity2.getY();
        int bulletX = entity1.getX();
        int bulletY = entity1.getY();
        
        // Check if bullet coordinates are within tank bounding box
        return bulletX >= tankX && bulletX <= tankX + 30 &&
               bulletY >= tankY && bulletY <= tankY + 30;
    }
}