/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when bullets hit tanks or go out of bounds.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets going out of bounds.
     * This method updates the game state by removing collided bullets and reducing tank health.
     * 
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet if out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.takeDamage(bullet.getDamage());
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
                
                // Check if bullet hits enemy
                if (isColliding(bullet, enemy)) {
                    enemy.takeDamage(bullet.getDamage());
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and tank are colliding.
     * This is a simplified collision detection using bounding boxes.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assuming tank has a size of 30x30 pixels
        int tankSize = 30;
        int bulletSize = 5;
        
        return (bullet.getX() >= tank.getX() && 
                bullet.getX() <= tank.getX() + tankSize &&
                bullet.getY() >= tank.getY() && 
                bullet.getY() <= tank.getY() + tankSize);
    }
}