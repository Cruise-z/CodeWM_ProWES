/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies);
        
        // Check bullet-map collisions
        checkBulletMapCollisions(bullets, map);
        
        // Check bullet-tank collisions
        checkBulletTankCollisions(bullets, player, enemies);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies) {
        // Check collision between player and each enemy
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle collision (e.g., reduce health)
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and map boundaries.
     *
     * @param bullets array of active bullets
     * @param map the game map
     */
    private void checkBulletMapCollisions(Bullet[] bullets, Map map) {
        // Check each bullet for map boundary collision
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check if bullet is outside map boundaries
                if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    // Remove bullet (mark as null in array)
                    // Note: In a real implementation, this would require array management
                }
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     *
     * @param bullets array of active bullets
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check each bullet against player and enemies
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet (mark as null in array)
                }
                
                // Check collision with each enemy tank
                for (Tank enemy : enemies) {
                    if (isColliding(bullet, enemy)) {
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove bullet (mark as null in array)
                    }
                }
            }
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * Uses axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Get positions and dimensions of both entities
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int w1 = entity1.getWidth();
        int h1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int w2 = entity2.getWidth();
        int h2 = entity2.getHeight();
        
        // Check for intersection
        return x1 < x2 + w2 && 
               x1 + w1 > x2 && 
               y1 < y2 + h2 && 
               y1 + h1 > y2;
    }
}