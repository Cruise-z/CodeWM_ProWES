/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and ensures
     * tanks don't move outside the map boundaries.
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
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                game.removeBullet(bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    game.removeBullet(bullet);
                    break;
                }
            }
        }
        
        // Check if tanks are outside map boundaries
        checkTankBoundaries(player, mapBounds);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankBoundaries(enemy, mapBounds);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 &&
               entity1.getX() + 10 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&
               entity1.getY() + 10 > entity2.getY();
    }
    
    /**
     * Checks if a tank is outside the map boundaries and adjusts its position.
     *
     * @param tank the tank to check
     * @param mapBounds the map boundaries
     */
    private void checkTankBoundaries(Tank tank, Rectangle mapBounds) {
        if (tank == null) {
            return;
        }
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Adjust x position if outside boundaries
        if (tankX < mapBounds.x) {
            tank.setX(mapBounds.x);
        } else if (tankX > mapBounds.x + mapBounds.width - 30) {
            tank.setX(mapBounds.x + mapBounds.width - 30);
        }
        
        // Adjust y position if outside boundaries
        if (tankY < mapBounds.y) {
            tank.setY(mapBounds.y);
        } else if (tankY > mapBounds.y + mapBounds.height - 30) {
            tank.setY(mapBounds.y + mapBounds.height - 30);
        }
    }
}