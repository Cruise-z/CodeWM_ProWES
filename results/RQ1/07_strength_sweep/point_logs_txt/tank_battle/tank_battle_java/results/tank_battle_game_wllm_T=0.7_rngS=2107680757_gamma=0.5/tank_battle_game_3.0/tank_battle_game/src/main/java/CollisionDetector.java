/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and player tank
        for (Bullet bullet : bullets) {
            if (bullet != null && player != null) {
                // Simple distance-based collision detection
                int dx = bullet.getX() - player.getX();
                int dy = bullet.getY() - player.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank radius is 10 units for collision detection
                if (distanceSquared < 100) { // 10 * 10
                    // Player hit by bullet
                    player.takeDamage(10);
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            if (enemy == null) continue;
            
            for (Bullet bullet : bullets) {
                if (bullet == null) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assuming tank radius is 10 units for collision detection
                if (distanceSquared < 100) { // 10 * 10
                    // Enemy hit by bullet
                    enemy.takeDamage(10);
                    
                    // Remove the bullet since it hit something
                    removeBullet(bullet, bullets);
                    break; // Move to next enemy after hit
                }
            }
        }
        
        // Check collisions between player and enemy tanks
        for (Tank enemy : enemies) {
            if (enemy == null) continue;
            
            int dx = player.getX() - enemy.getX();
            int dy = player.getY() - enemy.getY();
            int distanceSquared = dx * dx + dy * dy;
            
            // Assuming tank radius is 10 units for collision detection
            if (distanceSquared < 100) { // 10 * 10
                // Player and enemy collided
                player.takeDamage(5);
                enemy.takeDamage(5);
            }
        }
    }
    
    /**
     * Removes a bullet from the bullets array.
     * 
     * @param bullet The bullet to remove
     * @param bullets The array of bullets
     */
    private void removeBullet(Bullet bullet, Bullet[] bullets) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null; // Mark as removed
                break;
            }
        }
    }
}