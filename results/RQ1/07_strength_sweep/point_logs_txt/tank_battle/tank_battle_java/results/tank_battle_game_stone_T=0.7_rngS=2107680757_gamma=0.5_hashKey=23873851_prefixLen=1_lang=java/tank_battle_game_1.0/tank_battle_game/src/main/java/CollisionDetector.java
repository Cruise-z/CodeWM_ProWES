/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the game state accordingly when collisions occur.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - enemyX;
                int dy = bulletY - enemyY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected (bullet hits enemy)
                if (distance < 20) { // Assuming 20 is the collision radius
                    // Remove the bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    System.arraycopy(bullets, 0, newBullets, 0, i);
                    System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                    game.setBullets(newBullets);
                    
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 25);
                    
                    // If enemy is destroyed, remove it
                    if (enemy.getHealth() <= 0) {
                        // In a real implementation, we'd want to properly remove the enemy
                        // For now, we'll just mark it as destroyed (set health to 0)
                        enemy.setHealth(0);
                    }
                    
                    break; // Break inner loop since bullet is destroyed
                }
            }
            
            // Check collision with player tank
            int playerX = player.getX();
            int playerY = player.getY();
            
            // Simple distance-based collision detection
            int dx = bulletX - playerX;
            int dy = bulletY - playerY;
            double distance = Math.sqrt(dx * dx + dy * dy);
            
            // If collision detected (bullet hits player)
            if (distance < 20) { // Assuming 20 is the collision radius
                // Remove the bullet
                Bullet[] newBullets = new Bullet[bullets.length - 1];
                System.arraycopy(bullets, 0, newBullets, 0, i);
                System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                game.setBullets(newBullets);
                
                // Reduce player health
                player.setHealth(player.getHealth() - 25);
                
                break; // Break inner loop since bullet is destroyed
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove the bullet
                Bullet[] newBullets = new Bullet[bullets.length - 1];
                System.arraycopy(bullets, 0, newBullets, 0, i);
                System.arraycopy(bullets, i + 1, newBullets, i, bullets.length - i - 1);
                game.setBullets(newBullets);
                
                break; // Break inner loop since bullet is destroyed
            }
        }
    }
}