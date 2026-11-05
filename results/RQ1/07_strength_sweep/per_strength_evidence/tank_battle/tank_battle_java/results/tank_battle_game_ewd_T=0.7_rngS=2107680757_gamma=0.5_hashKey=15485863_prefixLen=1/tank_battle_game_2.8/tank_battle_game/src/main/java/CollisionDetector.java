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
                    // such as using a collection or marking for removal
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
        
        Map.Rectangle boundaries = map.getBoundaries();
        
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (bullet.getY() < boundaries.getY() || 
                bullet.getY() > boundaries.getY() + boundaries.getHeight() ||
                bullet.getX() < boundaries.getX() || 
                bullet.getX() > boundaries.getX() + boundaries.getWidth()) {
                // Handle bullet out of bounds - remove bullet
                // In a real implementation, this would be handled differently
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
        
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check if player is outside map boundaries
        if (player.getY() < boundaries.getY() || 
            player.getY() > boundaries.getY() + boundaries.getHeight() - player.getHeight() ||
            player.getX() < boundaries.getX() || 
            player.getX() > boundaries.getX() + boundaries.getWidth() - player.getWidth()) {
            // Handle player out of bounds - reset position or handle accordingly
            // In a real implementation, this would be handled differently
        }
    }
    
    /**
     * Checks if two game objects are colliding using bounding box collision detection.
     * 
     * @param obj1 first game object
     * @param obj2 second game object
     * @return true if objects are colliding, false otherwise
     */
    private boolean isColliding(GameEntity obj1, GameEntity obj2) {
        if (obj1 == null || obj2 == null) {
            return false;
        }
        
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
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