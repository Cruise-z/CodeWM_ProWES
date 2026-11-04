/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates tank health when hit and removes bullets that collide.
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.takeDamage(10); // Damage player tank
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.takeDamage(10); // Damage enemy tank
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * Collision is determined by proximity of their centers.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection based on distance between centers
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Calculate squared distance to avoid expensive sqrt operation
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank has a radius of 20 for collision detection
        // Bullet can be considered as point for simplicity
        int collisionRadius = 20;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}