/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when tanks, bullets, and map boundaries interact.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check if bullet is out of map boundaries
                if (!mapBoundaries.contains(bullet.getX(), bullet.getY()) ||
                    !mapBoundaries.contains(bullet.getX() + bullet.getWidth(), bullet.getY() + bullet.getHeight())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, mapBoundaries);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, mapBoundaries);
            }
        }
        
        // Check collisions between bullets and tanks
        checkBulletTankCollisions(bullets, player, enemies);
    }
    
    /**
     * Checks if a tank collides with map boundaries and adjusts its position if needed.
     * 
     * @param tank the tank to check
     * @param boundaries the map boundaries
     */
    private void checkTankBoundaryCollisions(Tank tank, Rectangle boundaries) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < boundaries.x) {
            tank.setX(boundaries.x);
        } else if (tankX + tankWidth > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width - tankWidth);
        }
        
        if (tankY < boundaries.y) {
            tank.setY(boundaries.y);
        } else if (tankY + tankHeight > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height - tankHeight);
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     * 
     * @param bullets array of bullets
     * @param player the player tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollisions(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check collisions with player tank
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check collision with player tank
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(bullet, enemy)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove bullet
                        bullets[i] = null;
                        break; // Break after first hit to avoid double counting
                    }
                }
            }
        }
    }
    
    /**
     * Determines if two rectangular objects are colliding.
     * 
     * @param obj1 the first object
     * @param obj2 the second object
     * @return true if the objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }
}