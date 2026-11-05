/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and player tank
        if (player != null) {
            for (int i = 0; i < bullets.length; i++) {
                Bullet bullet = bullets[i];
                if (bullet != null && isColliding(player, bullet)) {
                    // Handle player hit by bullet
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove the bullet that hit the player
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            if (enemy != null) {
                for (int j = 0; j < bullets.length; j++) {
                    Bullet bullet = bullets[j];
                    if (bullet != null && isColliding(enemy, bullet)) {
                        // Handle enemy hit by bullet
                        enemy.setHealth(enemy.getHealth() - 10);
                        
                        // Remove the bullet that hit the enemy
                        bullets[j] = null;
                        
                        // Remove the enemy if health drops to zero or below
                        if (enemy.getHealth() <= 0) {
                            enemies[i] = null;
                        }
                    }
                }
            }
        }
        
        // Update bullets array to remove null entries
        // This is a simple implementation - in a real game, you might want to use a more efficient data structure
        int validBulletCount = 0;
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                validBulletCount++;
            }
        }
        
        if (validBulletCount < bullets.length) {
            Bullet[] newBullets = new Bullet[validBulletCount];
            int index = 0;
            for (Bullet bullet : bullets) {
                if (bullet != null) {
                    newBullets[index++] = bullet;
                }
            }
            game.setBullets(newBullets);
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30 and bullet size is 5x5
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Check if bullet is within tank bounds
        return (bulletX >= tankX && bulletX <= tankX + 30 &&
                bulletY >= tankY && bulletY <= tankY + 30);
    }
}