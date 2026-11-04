/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates game state accordingly.
     * 
     * @param game The current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet
                removeBullet(game, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove bullet
                    removeBullet(game, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
        }
        
        // Check if any enemies are destroyed
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i].getHealth() <= 0) {
                // Enemy destroyed - remove from game
                // Note: This is a simplified implementation
                // In a real game, you might want to handle this differently
            }
        }
        
        // Check if player is destroyed
        if (player.getHealth() <= 0) {
            // Player destroyed - game over logic would go here
            // For now, we'll just set player health to 0
            player.setHealth(0);
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet position is within tank bounds
        // For simplicity, assume tank is a point (or very small area)
        // In a real implementation, you might have tank dimensions
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Simple distance-based collision detection
        // If bullet is close enough to tank, consider it a hit
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision threshold - adjust as needed
        return distance < 20; // If distance is less than 20 pixels, consider collision
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game The current game instance
     * @param index The index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets array
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(currentBullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(currentBullets, index + 1, newBullets, index, 
                        currentBullets.length - index - 1);
        
        // Update the game's bullets array
        game.setBullets(newBullets);
    }
}