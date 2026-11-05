/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove the bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove the bullet
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is outside map boundaries
            if (bullet.getX() < 0 || bullet.getX() > map.getWidth() ||
                bullet.getY() < 0 || bullet.getY() > map.getHeight()) {
                bullets[i] = null; // Remove the bullet
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection: check if bullet is within tank bounds
        // Assuming tank size is 20x20 pixels for collision detection
        final int TANK_SIZE = 20;
        
        return entity2.getX() >= entity1.getX() && 
               entity2.getX() <= entity1.getX() + TANK_SIZE &&
               entity2.getY() >= entity1.getY() && 
               entity2.getY() <= entity1.getY() + TANK_SIZE;
    }
}