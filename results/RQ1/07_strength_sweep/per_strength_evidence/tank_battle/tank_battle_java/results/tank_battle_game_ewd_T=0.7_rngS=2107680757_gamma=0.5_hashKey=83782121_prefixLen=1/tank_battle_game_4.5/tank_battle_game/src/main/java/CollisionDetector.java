/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks in the game.
     * This method checks for collisions between all active bullets and all tanks
     * (both player and enemies), updating health and removing collided entities.
     *
     * @param game The game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue; // Move to next bullet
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
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    
                    // If enemy health reaches zero, remove enemy
                    if (enemy.getHealth() <= 0) {
                        enemies[j] = null;
                    }
                    
                    break; // Move to next bullet after collision
                }
            }
        }
    }
    
    /**
     * Determines if a bullet and a tank are colliding.
     * Collision is detected when the bullet's position is within the tank's bounds.
     *
     * @param bullet The bullet to check collision with
     * @param tank The tank to check collision with
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simplified collision detection:
        // Check if bullet position is within tank's bounds (assuming tank is a square of size 20x20)
        int tankSize = 20;
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        return (bulletX >= tankX && bulletX <= tankX + tankSize &&
                bulletY >= tankY && bulletY <= tankY + tankSize);
    }
}