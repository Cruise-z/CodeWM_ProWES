/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank and handles the collision.
     * 
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player player tank to check for collisions
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null || !bullet.isActive()) {
                continue;
            }
            
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - deactivate bullet and reduce enemy health
                    bullet.deactivate();
                    enemy.getHealth(); // This would normally reduce health
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision - deactivate bullet and reduce player health
                bullet.deactivate();
                player.getHealth(); // This would normally reduce health
            }
        }
    }
    
    /**
     * Detects boundary collisions for tanks.
     * This method checks if any tank has moved outside the map boundaries.
     * 
     * @param tanks array of tanks to check for boundary collisions
     * @param map the game map defining boundaries
     */
    public void detectBoundaryCollisions(Tank[] tanks, Map map) {
        for (Tank tank : tanks) {
            if (tank == null) {
                continue;
            }
            
            // Check if tank is outside map boundaries
            if (!map.isInBounds(tank.getX(), tank.getY())) {
                // Handle boundary collision - could involve stopping movement or respawning
                // For now, we'll just log it or handle as needed
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple point-based collision detection.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet and tank occupy the same position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}