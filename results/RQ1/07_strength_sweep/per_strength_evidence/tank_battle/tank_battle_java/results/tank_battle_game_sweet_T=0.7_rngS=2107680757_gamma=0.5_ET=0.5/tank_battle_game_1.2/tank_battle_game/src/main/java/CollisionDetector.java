/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as between tanks and map boundaries.
     *
     * @param game the game instance containing all entities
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
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(bullet, enemy)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove bullet
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null && enemy.getHealth() > 0) {
                checkTankBoundaryCollisions(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple point-based collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple collision detection: check if bullet position matches tank position
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple point-based collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple collision detection: check if tank position matches bullet position
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
    
    /**
     * Checks for collisions between a tank and map boundaries.
     * If a tank goes out of bounds, it will be moved back into the playable area.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        java.awt.Rectangle boundaries = map.getBoundaries();
        
        // Adjust tank position if it goes out of bounds
        if (tankX < boundaries.x) {
            tank.setX(boundaries.x);
        } else if (tankX > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width);
        }
        
        if (tankY < boundaries.y) {
            tank.setY(boundaries.y);
        } else if (tankY > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height);
        }
    }
}