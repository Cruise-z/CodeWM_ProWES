/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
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
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check player collisions with map boundaries
        checkTankMapCollision(player, mapBounds);
        
        // Check enemy collisions with map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                checkTankMapCollision(enemy, mapBounds);
            }
        }
        
        // Check bullet collisions with map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                checkBulletMapCollision(bullet, mapBounds);
            }
        }
        
        // Check player bullet collisions
        checkPlayerBulletCollisions(player, enemies, bullets);
        
        // Check enemy bullet collisions
        checkEnemyBulletCollisions(player, enemies, bullets);
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param mapBounds the map boundaries
     */
    private void checkTankMapCollision(Tank tank, java.awt.Rectangle mapBounds) {
        if (tank == null || !tank.isAlive()) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (tankX < 0 || tankX > mapBounds.width || tankY < 0 || tankY > mapBounds.height) {
            // Tank hit boundary, reduce health
            tank.takeDamage(10);
        }
    }
    
    /**
     * Checks if a bullet collides with map boundaries.
     * 
     * @param bullet the bullet to check
     * @param mapBounds the map boundaries
     */
    private void checkBulletMapCollision(Bullet bullet, java.awt.Rectangle mapBounds) {
        if (bullet == null) {
            return;
        }
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is outside map boundaries
        if (bulletX < 0 || bulletX > mapBounds.width || bulletY < 0 || bulletY > mapBounds.height) {
            // Remove bullet (set to null)
            // Note: This requires the calling method to handle nulling the bullet reference
        }
    }
    
    /**
     * Checks collisions between player bullets and enemies.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     */
    private void checkPlayerBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        if (player == null || !player.isAlive()) {
            return;
        }
        
        // Check each bullet fired by player
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        // Hit enemy, reduce enemy health
                        enemy.takeDamage(25);
                        
                        // Remove bullet (set to null)
                        // Note: This requires the calling method to handle nulling the bullet reference
                    }
                }
            }
        }
    }
    
    /**
     * Checks collisions between enemy bullets and player.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     */
    private void checkEnemyBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets) {
        if (player == null || !player.isAlive()) {
            return;
        }
        
        // Check each bullet fired by enemies
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player
            if (isColliding(bullet, player)) {
                // Hit player, reduce player health
                player.takeDamage(10);
                
                // Remove bullet (set to null)
                // Note: This requires the calling method to handle nulling the bullet reference
            }
        }
    }
    
    /**
     * Determines if two entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Tank entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Simple distance-based collision detection
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming both tanks have a radius of 25 for collision detection
        int collisionRadius = 25;
        return distanceSquared <= (collisionRadius * collisionRadius);
    }
    
    /**
     * Determines if a bullet and tank are colliding.
     * 
     * @param bullet the bullet
     * @param tank the tank
     * @return true if bullet and tank are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return false;
        }
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Simple distance-based collision detection
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming tank has a radius of 25 for collision detection
        int collisionRadius = 25;
        return distanceSquared <= (collisionRadius * collisionRadius);
    }
}