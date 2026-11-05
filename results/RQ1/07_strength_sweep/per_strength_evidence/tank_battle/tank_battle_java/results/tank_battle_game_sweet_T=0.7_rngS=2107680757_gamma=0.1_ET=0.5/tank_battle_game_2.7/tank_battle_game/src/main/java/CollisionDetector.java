/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (!isWithinBoundaries(bullet, mapBoundaries)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 1);
                
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip dead enemies
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Check if bullet collides with enemy
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 1);
                    
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param boundaries the map boundaries
     * @return true if bullet is within boundaries, false otherwise
     */
    private boolean isWithinBoundaries(Bullet bullet, Rectangle boundaries) {
        return bullet.getX() >= boundaries.x && 
               bullet.getX() <= boundaries.x + boundaries.width &&
               bullet.getY() >= boundaries.y && 
               bullet.getY() <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if two game entities (tank and bullet) are colliding.
     * 
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection based on position proximity
        // In a real implementation, this could use more sophisticated collision detection
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define collision threshold (distance within which collision occurs)
        final int COLLISION_THRESHOLD = 10;
        
        // Calculate distance between tank and bullet
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Return true if distance is less than threshold
        return distanceSquared <= COLLISION_THRESHOLD * COLLISION_THRESHOLD;
    }
}