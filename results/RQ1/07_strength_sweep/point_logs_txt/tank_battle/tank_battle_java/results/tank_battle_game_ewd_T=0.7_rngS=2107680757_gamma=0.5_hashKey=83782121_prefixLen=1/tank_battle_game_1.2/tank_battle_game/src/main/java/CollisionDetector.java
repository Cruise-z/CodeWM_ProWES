/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating scores accordingly.
     * This method checks for collisions between all active bullets and all tanks
     * (both player and enemies), and handles the appropriate responses.
     *
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25); // Apply damage to player
                    bullets[i] = null; // Remove bullet
                    continue; // Skip further checks for this bullet
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25); // Apply damage to enemy
                        bullets[i] = null; // Remove bullet
                        break; // Move to next bullet after handling collision
                    }
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    bullets[i] = null; // Remove bullet that went out of bounds
                }
            }
        }
    }
    
    /**
     * Helper method to determine if two entities are colliding.
     * This simple implementation uses bounding box collision detection.
     *
     * @param bullet the bullet entity
     * @param tank the tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision - assuming both are represented as points
        // For a more accurate implementation, we could use actual tank dimensions
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Define a small collision radius (in pixels)
        final int COLLISION_RADIUS = 15;
        
        // Calculate distance between bullet and tank
        int deltaX = bulletX - tankX;
        int deltaY = bulletY - tankY;
        int distanceSquared = deltaX * deltaX + deltaY * deltaY;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= COLLISION_RADIUS * COLLISION_RADIUS;
    }
}