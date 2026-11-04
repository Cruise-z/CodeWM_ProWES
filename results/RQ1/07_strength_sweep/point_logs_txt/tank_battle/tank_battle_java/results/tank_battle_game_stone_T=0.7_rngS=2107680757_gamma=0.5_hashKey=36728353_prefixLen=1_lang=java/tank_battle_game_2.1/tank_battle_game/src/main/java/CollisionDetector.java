/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule for detecting collisions between tanks,
 * bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkTankCollisions(player, enemies);
        
        // Check bullet collisions
        checkBulletCollisions(player, enemies, bullets, map);
        
        // Check map boundary collisions
        checkBoundaryCollisions(player, enemies, bullets, map);
    }
    
    /**
     * Checks for collisions between tanks.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkTankCollisions(Tank player, Tank[] enemies) {
        // Check player against each enemy
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle tank-tank collision (e.g., reduce health)
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and other entities.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    private void checkBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player (if bullet was fired by enemy)
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with each enemy
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet from array
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks for collisions between entities and map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    private void checkBoundaryCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player boundary collision
        if (!map.isWithinBoundaries(player.getX(), player.getY()) ||
            !map.isWithinBoundaries(player.getX() + player.getWidth(), 
                                   player.getY() + player.getHeight())) {
            player.setHealth(player.getHealth() - 5);
        }
        
        // Check enemy boundary collisions
        for (Tank enemy : enemies) {
            if (!map.isWithinBoundaries(enemy.getX(), enemy.getY()) ||
                !map.isWithinBoundaries(enemy.getX() + enemy.getWidth(), 
                                       enemy.getY() + enemy.getHeight())) {
                enemy.setHealth(enemy.getHealth() - 5);
            }
        }
        
        // Check bullet boundary collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY()) ||
                !map.isWithinBoundaries(bullet.getX() + bullet.getWidth(), 
                                       bullet.getY() + bullet.getHeight())) {
                // Remove bullet from array
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}