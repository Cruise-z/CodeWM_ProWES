/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /** 
     * Detect collisions between bullets and tanks, updating game state accordingly
     * 
     * @param game Game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (isColliding(player, bulletX, bulletY)) {
                // Reduce player health when hit
                int newHealth = player.getHealth() - 10;
                player.setHealth(newHealth);
                
                // Remove bullet from game
                removeBulletAtIndex(game, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue; // Skip null enemies
                
                if (isColliding(enemy, bulletX, bulletY)) {
                    // Reduce enemy health when hit
                    int newHealth = enemy.getHealth() - 10;
                    enemy.setHealth(newHealth);
                    
                    // Remove bullet from game
                    removeBulletAtIndex(game, i);
                    i--; // Adjust index after removal
                    break; // Break inner loop as bullet is now removed
                }
            }
        }
        
        // Check if any bullets have gone out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove out-of-bounds bullet
                removeBulletAtIndex(game, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /** 
     * Helper method to check if a tank collides with a bullet position
     * 
     * @param tank Tank to check collision with
     * @param bulletX X coordinate of bullet
     * @param bulletY Y coordinate of bullet
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, int bulletX, int bulletY) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple collision detection: if bullet position is within tank bounds
        // Assuming tank has a fixed size (e.g., 30x30 pixels)
        final int TANK_SIZE = 30;
        return bulletX >= tankX && bulletX <= tankX + TANK_SIZE &&
               bulletY >= tankY && bulletY <= tankY + TANK_SIZE;
    }
    
    /** 
     * Helper method to remove a bullet from the game's bullet array at a specific index
     * 
     * @param game Game instance containing bullets
     * @param index Index of bullet to remove
     */
    private void removeBulletAtIndex(Game game, int index) {
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length - 1];
        
        // Copy bullets before the index
        System.arraycopy(oldBullets, 0, newBullets, 0, index);
        
        // Copy bullets after the index
        System.arraycopy(oldBullets, index + 1, newBullets, index, 
                        oldBullets.length - index - 1);
        
        // Update game's bullet array
        game.setBullets(newBullets);
    }
}