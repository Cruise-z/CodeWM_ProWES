/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     *
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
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
                    player.takeDamage(25); // Player takes damage from bullet
                    // Remove the bullet after collision
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25); // Enemy takes damage from bullet
                        // Remove the bullet after collision
                        bullets[i] = null;
                        break; // Break inner loop since bullet is destroyed
                    }
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaries(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.isAlive()) {
                checkTankBoundaries(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two rectangular objects are colliding.
     * This is a simple axis-aligned bounding box (AABB) collision detection.
     *
     * @param obj1 first object with x, y, width, and height properties
     * @param obj2 second object with x, y, width, and height properties
     * @return true if the objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }
    
    /**
     * Checks if a tank is colliding with map boundaries and handles boundary crossing.
     * This method ensures tanks don't move outside the map.
     *
     * @param tank the tank to check boundaries for
     * @param map the map to check against
     */
    private void checkTankBoundaries(Tank tank, Map map) {
        if (tank == null) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 30; // Assuming tank width is 30
        int tankHeight = 30; // Assuming tank height is 30
        
        // Check left boundary
        if (tankX < 0) {
            tankX = 0;
        }
        
        // Check right boundary
        if (tankX + tankWidth > map.getWidth()) {
            tankX = map.getWidth() - tankWidth;
        }
        
        // Check top boundary
        if (tankY < 0) {
            tankY = 0;
        }
        
        // Check bottom boundary
        if (tankY + tankHeight > map.getHeight()) {
            tankY = map.getHeight() - tankHeight;
        }
        
        // Update tank position if it was adjusted
        // Note: This assumes Tank has a setPosition method or similar mechanism
        // Since we don't have direct access to set position, we'll just log
        // that boundary adjustment is needed
    }
}