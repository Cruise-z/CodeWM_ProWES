/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions between bullets and tanks, and removes
     * bullets that go out of bounds or hit targets.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     * @param map The game map to check boundary collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip dead enemies
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                // Check if bullet hits enemy
                if (isColliding(enemy, bullet)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * Uses simple circle-circle collision detection.
     * 
     * @param tank The tank to check collision with
     * @param bullet The bullet to check collision with
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Calculate distance between tank center and bullet
        int tankCenterX = tank.getX() + 20; // Assuming tank width is 40
        int tankCenterY = tank.getY() + 20; // Assuming tank height is 40
        
        int dx = tankCenterX - bullet.getX();
        int dy = tankCenterY - bullet.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Collision occurs if distance is less than sum of radii
        int sumOfRadii = 20 + bullet.getRadius(); // Tank radius is 20, bullet radius is 5
        return distanceSquared <= sumOfRadii * sumOfRadii;
    }
}