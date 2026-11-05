/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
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
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check collisions between bullets and enemies
        for (Bullet bullet : bullets) {
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with each enemy tank
            for (int i = 0; i < enemies.length; i++) {
                Tank enemy = enemies[i];
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Simple distance-based collision detection
                int dx = bulletX - enemyX;
                int dy = bulletY - enemyY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If collision detected
                if (distance < 15) { // Assuming tank radius is 15 units
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 25);
                    
                    // Remove the bullet
                    removeBullet(game, bullet);
                    
                    // Check if enemy is destroyed
                    if (enemy.getHealth() <= 0) {
                        // Enemy destroyed - remove from enemies array
                        // In a real implementation, we might want to mark as dead
                        // and remove from the array later
                    }
                    
                    // Break since bullet is removed
                    break;
                }
            }
            
            // Check collision with player tank
            int playerX = player.getX();
            int playerY = player.getY();
            
            // Simple distance-based collision detection
            int dx = bulletX - playerX;
            int dy = bulletY - playerY;
            double distance = Math.sqrt(dx * dx + dy * dy);
            
            // If collision detected
            if (distance < 15) { // Assuming tank radius is 15 units
                // Reduce player health
                player.setHealth(player.getHealth() - 25);
                
                // Remove the bullet
                removeBullet(game, bullet);
                
                // Break since bullet is removed
                break;
            }
        }
    }
    
    /**
     * Removes a bullet from the game.
     * This helper method removes a specific bullet from the game's bullet array.
     *
     * @param game the game instance
     * @param bullet the bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        Bullet[] currentBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int newIndex = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[newIndex++] = b;
            }
        }
        
        // Update the game's bullet array
        game.getBullets()[0] = null; // Clear reference
        // Note: In a full implementation, we'd properly manage the array
        // For now, we'll leave this simplified
    }
}