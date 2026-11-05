/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /** 
     * Detect collisions between bullets and tanks, as well as bullets and map boundaries
     * 
     * @param game Game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (enemies and player)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check collision with player tank
            if (isColliding(player, bulletX, bulletY)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from game
                removeBullet(bullets, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(enemy, bulletX, bulletY)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from game
                    removeBullet(bullets, i);
                    i--; // Adjust index after removal
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
        
        // Check if bullets are out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from game
                removeBullet(bullets, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /** 
     * Helper method to check if a tank and bullet are colliding
     * 
     * @param tank Tank to check collision with
     * @param bulletX X coordinate of bullet
     * @param bulletY Y coordinate of bullet
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, int bulletX, int bulletY) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple collision detection - check if bullet is within tank bounds
        // Assuming tank has a fixed size (e.g., 20x20 pixels)
        return Math.abs(tankX - bulletX) < 20 && Math.abs(tankY - bulletY) < 20;
    }
    
    /** 
     * Helper method to remove a bullet from the bullets array
     * 
     * @param bullets Array of bullets
     * @param index Index of bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Shift elements to fill the gap
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null
        bullets[bullets.length - 1] = null;
    }
}