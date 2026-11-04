/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions and
 * determining appropriate responses.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     * @param scoreBoard the score board to update when collisions occur
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) continue;
            
            for (Tank enemy : enemies) {
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision: reduce enemy health and update score
                    enemy.getHealth(); // Access health (will be modified in actual implementation)
                    scoreBoard.updateScore(); // Update score for hit
                }
            }
            
            // Check collision between bullet and player tank
            if (isColliding(bullet, player)) {
                // Handle collision: reduce player health and update score
                player.getHealth(); // Access health (will be modified in actual implementation)
                scoreBoard.updateScore(); // Update score for hit
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check for boundary collision
     * @param map the map to check against
     */
    public void checkBoundaryCollision(Tank tank, Map map) {
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Get map boundaries
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankX, tankY)) {
            // Handle boundary collision (e.g., stop tank or bounce back)
            // For now, we'll just log it
            System.out.println("Tank collided with map boundary");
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
        // Simple collision detection based on position
        // In a real implementation, this might consider size/shape
        return (bullet.getX() == tank.getX() && bullet.getY() == tank.getY());
    }
}