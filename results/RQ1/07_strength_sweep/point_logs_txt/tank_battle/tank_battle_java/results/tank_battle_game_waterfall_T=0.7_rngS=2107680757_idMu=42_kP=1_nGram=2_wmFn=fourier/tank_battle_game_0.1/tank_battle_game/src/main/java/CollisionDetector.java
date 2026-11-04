/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Rectangle mapBounds = map.getBoundaries();
        
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies, mapBounds);
        
        // Check bullet collisions
        checkBulletCollisions(player, enemies, bullets, mapBounds);
    }
    
    /**
     * Checks for collisions between player tank and enemy tanks.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param mapBounds the map boundaries
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies, Rectangle mapBounds) {
        // Check collision with map boundaries
        checkTankBoundaryCollision(player, mapBounds);
        
        // Check collision with enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && enemy != player) {
                checkTankTankCollision(player, enemy);
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and other game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param mapBounds the map boundaries
     */
    private void checkBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Rectangle mapBounds) {
        // Iterate through all bullets
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (!isWithinBounds(bullet, mapBounds)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param mapBounds the map boundaries
     */
    private void checkTankBoundaryCollision(Tank tank, Rectangle mapBounds) {
        if (tank == null) {
            return;
        }
        
        // Get tank position
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (tankX < mapBounds.x || tankX > mapBounds.x + mapBounds.width ||
            tankY < mapBounds.y || tankY > mapBounds.y + mapBounds.height) {
            // Reset tank position to within bounds
            tank.setX(Math.max(mapBounds.x, Math.min(tankX, mapBounds.x + mapBounds.width)));
            tank.setY(Math.max(mapBounds.y, Math.min(tankY, mapBounds.y + mapBounds.height)));
        }
    }
    
    /**
     * Checks collision between two tanks.
     * 
     * @param tank1 first tank
     * @param tank2 second tank
     */
    private void checkTankTankCollision(Tank tank1, Tank tank2) {
        if (tank1 == null || tank2 == null) {
            return;
        }
        
        // Simple collision detection based on position
        if (isColliding(tank1, tank2)) {
            // Simple bounce back effect
            // In a real implementation, this might involve more complex physics
            tank1.setHealth(tank1.getHealth() - 5);
            tank2.setHealth(tank2.getHealth() - 5);
        }
    }
    
    /**
     * Checks if a bullet is within map boundaries.
     * 
     * @param bullet the bullet to check
     * @param mapBounds the map boundaries
     * @return true if bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Rectangle mapBounds) {
        if (bullet == null) {
            return false;
        }
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX >= mapBounds.x && bulletX <= mapBounds.x + mapBounds.width &&
               bulletY >= mapBounds.y && bulletY <= mapBounds.y + mapBounds.height;
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        if (entity1 == null || entity2 == null) {
            return false;
        }
        
        // Simple collision detection based on position
        // Assuming both entities have getX() and getY() methods
        return Math.abs(entity1.getX() - entity2.getX()) < 20 &&
               Math.abs(entity1.getY() - entity2.getY()) < 20;
    }
    
    /**
     * Base class for game entities that can be checked for collision.
     */
    private abstract class GameEntity {
        public abstract int getX();
        public abstract int getY();
    }
}