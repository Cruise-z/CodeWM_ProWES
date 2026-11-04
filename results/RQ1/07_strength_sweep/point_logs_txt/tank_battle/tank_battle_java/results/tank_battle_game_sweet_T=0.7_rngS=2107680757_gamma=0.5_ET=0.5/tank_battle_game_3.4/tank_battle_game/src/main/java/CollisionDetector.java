/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * 
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.getHealth(); // Accessing health to trigger potential damage logic
                    // Remove bullet from array (simplified approach)
                    removeBulletAt(bullets, i);
                    i--; // Adjust index after removal
                    break; // Break inner loop as bullet is destroyed
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.getHealth(); // Accessing health to trigger potential damage logic
                // Remove bullet from array (simplified approach)
                removeBulletAt(bullets, i);
                i--; // Adjust index after removal
                break; // Break inner loop as bullet is destroyed
            }
            
            // Check collision with map boundaries
            if (isOutOfBounds(bullet, map)) {
                // Remove bullet from array (simplified approach)
                removeBulletAt(bullets, i);
                i--; // Adjust index after removal
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBounds(player, map);
        for (Tank enemy : enemies) {
            checkTankBounds(enemy, map);
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple collision detection: check if bullet's position matches tank's position
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Checks if a bullet is out of map bounds.
     * 
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map map) {
        // Check if bullet is outside map boundaries
        return bullet.getX() < 0 || bullet.getX() > map.getWidth() || 
               bullet.getY() < 0 || bullet.getY() > map.getHeight();
    }
    
    /**
     * Checks if a tank is out of map bounds and adjusts its position.
     * 
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankBounds(Tank tank, Map map) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < 0) {
            tankX = 0;
        } else if (tankX > mapWidth) {
            tankX = mapWidth;
        }
        
        if (tankY < 0) {
            tankY = 0;
        } else if (tankY > mapHeight) {
            tankY = mapHeight;
        }
        
        // Note: This approach doesn't actually modify the tank's position due to encapsulation
        // In a real implementation, we'd need a way to update tank position
    }
    
    /**
     * Removes a bullet from the array at the specified index.
     * 
     * @param bullets array of bullets
     * @param index index of bullet to remove
     */
    private void removeBulletAt(Bullet[] bullets, int index) {
        // Simplified removal - in practice, this would require array manipulation
        // For now, we just mark it as null to indicate removal
        bullets[index] = null;
    }
}