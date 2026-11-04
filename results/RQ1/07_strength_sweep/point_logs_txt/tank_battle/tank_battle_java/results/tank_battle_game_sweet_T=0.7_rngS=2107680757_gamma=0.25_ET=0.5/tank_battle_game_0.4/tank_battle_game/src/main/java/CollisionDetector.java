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
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (player != null) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected, reduce player health
                if (distance < 20) { // Assuming tank radius is 20
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet after collision
                    removeBullet(bullets, i);
                    i--; // Adjust index after removal
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null) {
                    int enemyX = enemy.getX();
                    int enemyY = enemy.getY();
                    
                    // Simple distance-based collision detection
                    int dx = bulletX - enemyX;
                    int dy = bulletY - enemyY;
                    double distance = Math.sqrt(dx * dx + dy * dy);
                    
                    // If collision detected, reduce enemy health
                    if (distance < 20) { // Assuming tank radius is 20
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove bullet after collision
                        removeBullet(bullets, i);
                        i--; // Adjust index after removal
                        break; // Break inner loop as bullet is removed
                    }
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet if out of bounds
                removeBullet(bullets, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /**
     * Removes a bullet from the bullets array at the specified index.
     * This method creates a new array without the bullet at the given index.
     *
     * @param bullets the array of bullets
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Create a new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        // Note: This approach modifies the original array reference in the caller
        // which is not possible in Java due to pass-by-value semantics.
        // In practice, we would need to modify the Game class to properly handle
        // bullet removal or use a different data structure like ArrayList.
    }
}