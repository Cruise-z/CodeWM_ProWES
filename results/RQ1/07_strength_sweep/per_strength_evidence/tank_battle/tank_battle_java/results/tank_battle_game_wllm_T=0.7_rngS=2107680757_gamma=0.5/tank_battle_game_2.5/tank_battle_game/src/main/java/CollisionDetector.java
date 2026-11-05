/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank and handles the collision response.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                // Simple distance-based collision detection
                int bulletX = bullet.getX();
                int bulletY = bullet.getY();
                int enemyX = enemy.getX();
                int enemyY = enemy.getY();
                
                // Calculate squared distance to avoid expensive sqrt operation
                int dx = bulletX - enemyX;
                int dy = bulletY - enemyY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume collision radius of 20 units for simplicity
                int collisionRadiusSquared = 20 * 20;
                
                if (distanceSquared <= collisionRadiusSquared) {
                    // Handle collision - reduce enemy health
                    enemy.health -= 10;
                    
                    // Remove the bullet
                    // Note: Actual implementation would require bullet removal logic
                    // For now, we just mark it as handled
                }
            }
            
            // Check collisions between bullets and player tank
            if (player != null) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Calculate squared distance
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume collision radius of 20 units for simplicity
                int collisionRadiusSquared = 20 * 20;
                
                if (distanceSquared <= collisionRadiusSquared) {
                    // Handle collision - reduce player health
                    player.health -= 10;
                    
                    // Remove the bullet
                    // Note: Actual implementation would require bullet removal logic
                    // For now, we just mark it as handled
                }
            }
        }
    }
    
    /**
     * Checks if tanks are colliding with map boundaries.
     * This method verifies that tanks stay within the playable area.
     * 
     * @param tanks Array of tanks to check for boundary collisions
     * @param map The game map containing boundaries
     */
    public void checkTankBoundaries(Tank[] tanks, Map map) {
        if (tanks == null || map == null) return;
        
        Rectangle boundaries = map.getBoundaries();
        
        for (Tank tank : tanks) {
            if (tank == null) continue;
            
            int tankX = tank.getX();
            int tankY = tank.getY();
            
            // Check if tank is outside boundaries
            if (!boundaries.contains(tankX, tankY)) {
                // Simple boundary correction - move tank back inside
                // This is basic logic; a more sophisticated implementation might involve
                // reflecting the tank or stopping its movement
                tankX = Math.max(boundaries.getX(), Math.min(boundaries.getX() + boundaries.getWidth(), tankX));
                tankY = Math.max(boundaries.getY(), Math.min(boundaries.getY() + boundaries.getHeight(), tankY));
                
                // Update tank position (this would require a setter method in Tank)
                // For now, we just note the collision occurred
            }
        }
    }
}