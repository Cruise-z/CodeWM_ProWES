/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /** 
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates the game state accordingly.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for player bullets with enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet is within map bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemies
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                // Simple distance-based collision detection
                int dx = bullet.getX() - enemy.getX();
                int dy = bullet.getY() - enemy.getY();
                int distanceSquared = dx * dx + dy * dy;
                
                // Assume tank radius is 20 for collision detection
                int tankRadius = 20;
                int collisionDistanceSquared = tankRadius * tankRadius;
                
                if (distanceSquared <= collisionDistanceSquared) {
                    // Collision detected - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 25);
                    
                    // Remove bullet
                    bullets[i] = null;
                    
                    // Break inner loop as bullet is destroyed
                    break;
                }
            }
        }
        
        // Check collisions for enemy bullets with player
        // (This would typically be handled in a more complex game)
        // For now, we'll just check player bullets against enemies
        
        // Check player tank collision with enemies (for simplicity)
        for (Tank enemy : enemies) {
            if (enemy == null || enemy.getHealth() <= 0) continue;
            
            int dx = player.getX() - enemy.getX();
            int dy = player.getY() - enemy.getY();
            int distanceSquared = dx * dx + dy * dy;
            
            // Assume tank radius is 20 for collision detection
            int tankRadius = 20;
            int collisionDistanceSquared = tankRadius * tankRadius;
            
            if (distanceSquared <= collisionDistanceSquared) {
                // Collision detected - reduce player health
                player.setHealth(player.getHealth() - 10);
            }
        }
    }
}