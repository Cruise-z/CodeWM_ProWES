/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly by removing collided bullets and damaging tanks.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of map bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                // Remove bullet from array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.takeDamage(25); // Player takes damage
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue; // Skip dead enemies
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(25); // Enemy takes damage
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop as bullet is destroyed
                }
            }
        }
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * Collision is detected when the bullet's position is close enough to the tank's position.
     *
     * @param tank the tank to check collision with
     * @param bullet the bullet to check collision with
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet is near tank center
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define collision radius (distance threshold)
        final int COLLISION_RADIUS = 20;
        
        // Calculate distance squared between tank and bullet
        int deltaX = tankX - bulletX;
        int deltaY = tankY - bulletY;
        int distanceSquared = deltaX * deltaX + deltaY * deltaY;
        
        // Compare with collision radius squared
        return distanceSquared <= COLLISION_RADIUS * COLLISION_RADIUS;
    }
}