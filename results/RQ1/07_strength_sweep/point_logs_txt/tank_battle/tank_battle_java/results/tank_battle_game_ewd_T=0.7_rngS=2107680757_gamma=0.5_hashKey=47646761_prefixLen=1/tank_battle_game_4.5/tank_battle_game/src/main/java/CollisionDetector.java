/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player Player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player
                player.takeDamage(10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    enemy.takeDamage(10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * 
     * @param bullet Bullet to check
     * @param tank Tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position matches tank position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}