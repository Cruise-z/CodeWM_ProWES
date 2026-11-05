/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                // Apply damage to player
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemies
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    // Apply damage to enemy
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection based on distance
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate distance between tank and bullet
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank and bullet have a radius of 10 for collision detection
        int collisionRadius = 10;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}