/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core rules for detecting when bullets hit tanks
 * and when tanks collide with map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks in the game.
     * Updates the health of tanks and removes hit bullets from the game.
     *
     * @param game Game instance containing all entities to check for collisions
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
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet from the array
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet from the array
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check if tanks go out of bounds
        checkTankBounds(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBounds(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two game entities (tank and bullet) are colliding.
     * A simple distance-based collision check is used.
     *
     * @param tank  Tank entity to check
     * @param bullet Bullet entity to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection using distance between centers
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Calculate squared distance to avoid sqrt operation
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank radius is 20 and bullet radius is 5
        // Collision occurs if distance is less than sum of radii
        int radiiSum = 20 + 5;
        return distanceSquared <= radiiSum * radiiSum;
    }
    
    /**
     * Checks if a tank is going out of map boundaries.
     * If so, moves the tank back within bounds.
     *
     * @param tank Tank to check
     * @param map  Game map
     */
    private void checkTankBounds(Tank tank, Map map) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Adjust tank position if out of bounds
        if (tankX < 0) {
            tank.setX(0);
        } else if (tankX > width) {
            tank.setX(width);
        }
        
        if (tankY < 0) {
            tank.setY(0);
        } else if (tankY > height) {
            tank.setY(height);
        }
    }
}