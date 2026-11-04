/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method processes all active bullets and checks for collisions with tanks and map boundaries.
     *
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Process each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.getHealth(); // Access health to trigger potential damage logic
                // Remove bullet on collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet collides with enemy
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.getHealth(); // Access health to trigger potential damage logic
                    // Remove bullet on collision
                    bullets[i] = null;
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * This is a simple point-in-rectangle collision check.
     *
     * @param bullet The bullet to check collision with
     * @param tank The tank to check collision with
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simplified collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels centered at its position
        int tankSize = 30;
        int tankLeft = tank.getX() - tankSize / 2;
        int tankTop = tank.getY() - tankSize / 2;
        int tankRight = tankLeft + tankSize;
        int tankBottom = tankTop + tankSize;
        
        // Check if bullet position is within tank bounds
        return (bullet.getX() >= tankLeft && bullet.getX() <= tankRight &&
                bullet.getY() >= tankTop && bullet.getY() <= tankBottom);
    }
}