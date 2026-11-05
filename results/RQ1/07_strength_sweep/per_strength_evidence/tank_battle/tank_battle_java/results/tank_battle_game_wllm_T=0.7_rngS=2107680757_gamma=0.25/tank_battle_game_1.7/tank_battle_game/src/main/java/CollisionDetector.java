/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method processes all active bullets and checks for collisions with tanks and map boundaries.
     * 
     * @param game The current game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check each bullet for collisions
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!map.isBulletWithinBounds(bullet)) {
                // Handle bullet going out of bounds (e.g., remove it)
                // In a full implementation, this would involve removing the bullet
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision with player
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                // In a full implementation, this would involve removing the bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    // In a full implementation, this would involve removing the bullet
                    break; // Break since one hit per bullet
                }
            }
        }
    }
    
    /**
     * Check if a bullet and tank are colliding.
     * This is a simple point-based collision detection.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position equals tank position
        return (bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }
}