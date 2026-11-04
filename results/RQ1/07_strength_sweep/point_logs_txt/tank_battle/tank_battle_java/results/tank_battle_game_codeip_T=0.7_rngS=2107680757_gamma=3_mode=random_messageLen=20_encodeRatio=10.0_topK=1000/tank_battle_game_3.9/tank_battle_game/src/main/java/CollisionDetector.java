/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks, as well as 
     * bullets and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundaries
            if (bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight() ||
                bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth()) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove bullet
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Calculate tank boundaries
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + 30; // Assuming tank size is 30x30
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + 30; // Assuming tank size is 30x30
        
        // Calculate bullet boundaries
        int bulletLeft = bullet.getX() - bullet.getSize() / 2;
        int bulletRight = bullet.getX() + bullet.getSize() / 2;
        int bulletTop = bullet.getY() - bullet.getSize() / 2;
        int bulletBottom = bullet.getY() + bullet.getSize() / 2;
        
        // Check for collision
        return bulletLeft < tankRight &&
               bulletRight > tankLeft &&
               bulletTop < tankBottom &&
               bulletBottom > tankTop;
    }
}