/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between player and enemies
        checkPlayerEnemyCollisions(player, enemies);
        
        // Check collisions between bullets and enemies
        checkBulletEnemyCollisions(bullets, enemies);
        
        // Check collisions between bullets and map boundaries
        checkBulletMapCollisions(bullets, map);
        
        // Check collisions between player and map boundaries
        checkPlayerMapCollisions(player, map);
    }
    
    /**
     * Checks for collisions between the player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkPlayerEnemyCollisions(Tank player, Tank[] enemies) {
        if (player == null) {
            return;
        }
        
        for (Tank enemy : enemies) {
            if (enemy == null) {
                continue;
            }
            
            // Simple bounding box collision detection
            if (isColliding(player, enemy)) {
                // Handle collision - reduce health
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and enemy tanks.
     * 
     * @param bullets array of bullets
     * @param enemies array of enemy tanks
     */
    private void checkBulletEnemyCollisions(Bullet[] bullets, Tank[] enemies) {
        if (bullets == null || enemies == null) {
            return;
        }
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                // Simple bounding box collision detection
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 20);
                    
                    // Remove bullet (set to null)
                    // In a real implementation, this would be handled differently
                    // For simplicity, we'll assume bullet is removed after collision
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
        if (bullets == null || map == null) {
            return;
        }
        
        Map.Rectangle mapBounds = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (bullet.getX() < mapBounds.getX() || 
                bullet.getX() > mapBounds.getX() + mapBounds.getWidth() ||
                bullet.getY() < mapBounds.getY() || 
                bullet.getY() > mapBounds.getY() + mapBounds.getHeight()) {
                
                // Remove bullet (set to null)
                // In a real implementation, this would be handled differently
                // For simplicity, we'll assume bullet is removed after going out of bounds
            }
        }
    }
    
    /**
     * Checks for collisions between the player tank and map boundaries.
     * 
     * @param player the player tank
     * @param map the game map
     */
    private void checkPlayerMapCollisions(Tank player, Map map) {
        if (player == null || map == null) {
            return;
        }
        
        Map.Rectangle mapBounds = map.getBoundaries();
        
        // Check if player is outside map boundaries
        if (player.getX() < mapBounds.getX() || 
            player.getX() > mapBounds.getX() + mapBounds.getWidth() ||
            player.getY() < mapBounds.getY() || 
            player.getY() > mapBounds.getY() + mapBounds.getHeight()) {
            
            // Handle boundary collision - prevent moving out of bounds
            // In a real implementation, this would adjust position or stop movement
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * Uses simple axis-aligned bounding box collision detection.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
    
    /**
     * Interface for game entities that can be checked for collisions.
     */
    private interface GameEntity {
        int getX();
        int getY();
        int getWidth();
        int getHeight();
    }
}