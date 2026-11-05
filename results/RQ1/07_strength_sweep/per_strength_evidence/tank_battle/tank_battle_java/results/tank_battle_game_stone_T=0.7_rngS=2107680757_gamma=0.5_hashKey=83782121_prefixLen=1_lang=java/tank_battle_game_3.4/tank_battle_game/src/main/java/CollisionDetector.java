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
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding based on their positions.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simplified collision detection - check if bullet is near tank
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = entity2.getX();
        int bulletY = entity2.getY();
        
        // Define collision radius
        int collisionRadius = 20;
        
        // Calculate distance between tank and bullet
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Checks if a tank collides with map boundaries and adjusts its position if needed.
     * 
     * @param tank The tank to check
     * @param map The map boundaries
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int width = map.getWidth();
        int height = map.getHeight();
        
        // Adjust tank position if it goes out of bounds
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