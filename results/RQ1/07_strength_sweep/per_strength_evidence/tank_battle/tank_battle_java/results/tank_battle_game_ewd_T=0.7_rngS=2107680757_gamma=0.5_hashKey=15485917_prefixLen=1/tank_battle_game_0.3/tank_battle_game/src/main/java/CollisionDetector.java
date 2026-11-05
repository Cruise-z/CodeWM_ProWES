/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     * @param scoreBoard the scoreboard to update when collisions occur
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Update score
                    scoreBoard.updateScore(10);
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Update score
                scoreBoard.updateScore(-5);
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check for boundary collision
     * @param map the map to check against
     */
    public void checkTankBoundaryCollision(Tank tank, Map map) {
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        // Check if tank is outside map boundaries
        if (tankX < 0 || tankX > mapWidth || tankY < 0 || tankY > mapHeight) {
            // Handle boundary collision - reduce tank health
            tank.setHealth(tank.getHealth() - 5);
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on position proximity
        // In a real implementation, this might use more sophisticated collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define collision threshold (distance within which collision occurs)
        int collisionThreshold = 20;
        
        // Calculate distance between bullet and tank
        int deltaX = Math.abs(bulletX - tankX);
        int deltaY = Math.abs(bulletY - tankY);
        
        // Simple distance check (could be improved with actual distance formula)
        return deltaX < collisionThreshold && deltaY < collisionThreshold;
    }
}