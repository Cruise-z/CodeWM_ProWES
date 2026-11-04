/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, enemies, player tank, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check collision with each enemy tank
                for (int j = 0; j < enemies.length; j++) {
                    if (enemies[j] != null && isColliding(bullet, enemies[j])) {
                        // Handle collision: reduce enemy health
                        enemies[j].setHealth(enemies[j].getHealth() - 10);
                        
                        // Remove bullet after collision
                        bullets[i] = null;
                        break;
                    }
                }
                
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    // Handle collision: reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Remove bullet after collision
                    bullets[i] = null;
                }
                
                // Check collision with map boundaries
                if (isOutOfBounds(bullet, map)) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between enemies and player
        for (int i = 0; i < enemies.length; i++) {
            if (enemies[i] != null && isColliding(enemies[i], player)) {
                // Handle collision: reduce both health
                enemies[i].setHealth(enemies[i].getHealth() - 5);
                player.setHealth(player.getHealth() - 5);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 &&
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 30 > entity2.getY();
    }
    
    /**
     * Checks if a bullet is out of map boundaries.
     * 
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map map) {
        Rectangle boundaries = map.getBoundaries();
        return bullet.getX() < boundaries.x || 
               bullet.getX() > boundaries.x + boundaries.width ||
               bullet.getY() < boundaries.y || 
               bullet.getY() > boundaries.y + boundaries.height;
    }
}