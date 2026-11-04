/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions between
 * tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game The game instance containing all entities to check for collisions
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
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break; // Break inner loop since bullet is destroyed
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two rectangular objects are colliding.
     * 
     * @param obj1 First object with x, y, width, and height
     * @param obj2 Second object with x, y, width, and height
     * @return true if the objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        return obj1.getX() < obj2.getX() + obj2.getWidth() &&
               obj1.getX() + obj1.getWidth() > obj2.getX() &&
               obj1.getY() < obj2.getY() + obj2.getHeight() &&
               obj1.getY() + obj1.getHeight() > obj2.getY();
    }
    
    /**
     * Checks if a tank collides with map boundaries and adjusts its position.
     * 
     * @param tank The tank to check
     * @param map The map boundaries
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        java.awt.Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 50; // Assuming tank width is 50
        int tankHeight = 50; // Assuming tank height is 50
        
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
}