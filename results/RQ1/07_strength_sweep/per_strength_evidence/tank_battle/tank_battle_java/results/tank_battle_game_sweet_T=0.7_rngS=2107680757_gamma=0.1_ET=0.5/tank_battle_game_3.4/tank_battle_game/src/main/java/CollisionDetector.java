/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks and bullets.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player tank and enemy tanks
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(bullets, player, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        // Simple collision detection - if player tank collides with any enemy tank,
        // both tanks take damage
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                if (isColliding(player, enemy)) {
                    player.takeDamage(10);
                    enemy.takeDamage(10);
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks (both player and enemies).
     *
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    player.takeDamage(20);
                    bullet.deactivate();
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.isAlive()) {
                        if (isColliding(bullet, enemy)) {
                            enemy.takeDamage(30);
                            bullet.deactivate();
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     *
     * @param bullets array of bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet != null && bullet.isActive()) {
                // Check if bullet is outside map boundaries
                if (bullet.getX() < boundaries.x || 
                    bullet.getY() < boundaries.y || 
                    bullet.getX() > boundaries.x + boundaries.width || 
                    bullet.getY() > boundaries.y + boundaries.height) {
                    bullet.deactivate();
                }
            }
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * This is a simple rectangle-based collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}