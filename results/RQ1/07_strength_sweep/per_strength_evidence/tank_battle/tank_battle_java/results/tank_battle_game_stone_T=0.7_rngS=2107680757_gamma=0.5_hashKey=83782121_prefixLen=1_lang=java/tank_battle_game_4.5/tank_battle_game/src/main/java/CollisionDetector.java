/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the pure rule logic for detecting when bullets hit tanks or
 * when tanks collide with map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating scores and health accordingly.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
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
            if (player != null && isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10); // Reduce player health
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
        
        // Check if tanks are colliding with map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries and adjusts its position if needed.
     * 
     * @param tank The tank to check
     * @param map The map to check against
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 50; // Assuming tank width is 50 units
        int tankHeight = 50; // Assuming tank height is 50 units
        
        java.awt.Rectangle boundaries = map.getBoundaries();
        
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
     * Determines if a tank and a bullet are colliding.
     * 
     * @param tank The tank to check
     * @param bullet The bullet to check
     * @return true if the tank and bullet are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Simple distance-based collision detection
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming tank radius is 25 and bullet radius is 5
        int collisionDistance = 25 + 5;
        return distanceSquared <= collisionDistance * collisionDistance;
    }
}