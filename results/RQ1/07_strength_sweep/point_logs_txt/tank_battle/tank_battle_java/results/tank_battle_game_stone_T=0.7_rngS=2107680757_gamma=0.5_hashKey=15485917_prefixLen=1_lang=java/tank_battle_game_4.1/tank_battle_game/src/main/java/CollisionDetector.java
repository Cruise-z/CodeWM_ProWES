/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies);
        
        // Check bullet collisions
        checkBulletCollisions(player, enemies, bullets, map);
        
        // Check boundary collisions
        checkBoundaryCollisions(player, bullets, map);
    }
    
    /**
     * Check for collisions between player tank and enemy tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies) {
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                if (isColliding(player, enemy)) {
                    // Handle tank-to-tank collision
                    player.setHealth(player.getHealth() - 10);
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Check for collisions between bullets and other entities.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player
                if (player != null && isColliding(bullet, player)) {
                    player.setHealth(player.getHealth() - 5);
                    bullets[i] = null; // Remove bullet
                    continue;
                }
                
                // Check collision with enemies
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null && isColliding(bullet, enemy)) {
                        enemy.setHealth(enemy.getHealth() - 20);
                        bullets[i] = null; // Remove bullet
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Check for collisions between entities and map boundaries.
     *
     * @param player the player tank
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBoundaryCollisions(Tank player, Bullet[] bullets, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check player boundary collision
        if (player != null) {
            if (player.getX() < boundaries.getX() || 
                player.getY() < boundaries.getY() || 
                player.getX() + player.getWidth() > boundaries.getX() + boundaries.getWidth() || 
                player.getY() + player.getHeight() > boundaries.getY() + boundaries.getHeight()) {
                player.setHealth(player.getHealth() - 5);
            }
        }
        
        // Check bullet boundary collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                if (bullet.getY() < boundaries.getY() || 
                    bullet.getY() + bullet.getHeight() > boundaries.getY() + boundaries.getHeight() ||
                    bullet.getX() < boundaries.getX() || 
                    bullet.getX() + bullet.getWidth() > boundaries.getX() + boundaries.getWidth()) {
                    bullets[i] = null; // Remove bullet
                }
            }
        }
    }
    
    /**
     * Determine if two entities are colliding.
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
    
    /**
     * Interface for entities that can be checked for collision.
     */
    interface Entity {
        int getX();
        int getY();
        int getWidth();
        int getHeight();
    }
}