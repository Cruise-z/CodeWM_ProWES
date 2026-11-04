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
     * @param player player tank to check for collisions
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
                
                // Calculate distance between bullet and enemy
                int dx = bulletX - enemyX;
                int dy = bulletY - enemyY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If distance is less than a threshold, consider it a collision
                if (distance < 10) { // Threshold for collision
                    // Handle collision (e.g., reduce enemy health)
                    enemy.getHealth(); // Just accessing to show usage
                    // In a real implementation, we might reduce health or remove tank
                }
            }
            
            // Check collision with player tank
            if (player != null) {
                int playerX = player.getX();
                int playerY = player.getY();
                
                // Calculate distance between bullet and player
                int dx = bulletX - playerX;
                int dy = bulletY - playerY;
                double distance = Math.sqrt(dx * dx + dy * dy);
                
                // If distance is less than a threshold, consider it a collision
                if (distance < 10) { // Threshold for collision
                    // Handle collision (e.g., reduce player health)
                    player.getHealth(); // Just accessing to show usage
                    // In a real implementation, we might reduce health or remove tank
                }
            }
        }
    }
    
    /**
     * Detects boundary collisions for a tank.
     * 
     * @param tank the tank to check for boundary collision
     * @param boundaries the map boundaries to check against
     */
    public void detectBoundaryCollision(Tank tank, Rectangle boundaries) {
        if (tank == null || boundaries == null) return;
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside boundaries
        if (!boundaries.contains(tankX, tankY)) {
            // Handle boundary collision (e.g., stop tank movement or wrap around)
            // In a real implementation, we might adjust position or trigger events
        }
    }
}