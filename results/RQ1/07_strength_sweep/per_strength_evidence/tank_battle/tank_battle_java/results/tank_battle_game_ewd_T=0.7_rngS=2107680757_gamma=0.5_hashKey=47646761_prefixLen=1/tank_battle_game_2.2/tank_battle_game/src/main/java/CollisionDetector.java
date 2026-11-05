/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic according to the game rules.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities including tanks, bullets, and map boundaries.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param map The game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check player-tank collisions
        checkPlayerTankCollisions(player, enemies, boundaries);
        
        // Check bullet collisions
        checkBulletCollisions(player, enemies, bullets, boundaries);
    }
    
    /**
     * Checks for collisions between player and enemy tanks.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param boundaries Map boundaries
     */
    private void checkPlayerTankCollisions(Tank player, Tank[] enemies, Map.Rectangle boundaries) {
        // Check collision with map boundaries
        checkTankBoundaryCollision(player, boundaries);
        
        // Check collision with enemy tanks
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle collision - reduce health or take other actions
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
            checkTankBoundaryCollision(enemy, boundaries);
        }
    }
    
    /**
     * Checks for collisions between bullets and other entities.
     * 
     * @param player The player tank
     * @param enemies Array of enemy tanks
     * @param bullets Array of bullets
     * @param boundaries Map boundaries
     */
    private void checkBulletCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map.Rectangle boundaries) {
        // Check each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with map boundaries
            if (isOutOfBounds(bullet, boundaries)) {
                // Remove bullet when out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank (enemy bullet)
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a tank is colliding with map boundaries.
     * 
     * @param tank The tank to check
     * @param boundaries Map boundaries
     */
    private void checkTankBoundaryCollision(Tank tank, Map.Rectangle boundaries) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 30;  // Assuming tank width
        int tankHeight = 30; // Assuming tank height
        
        // Check left boundary
        if (tankX < boundaries.getX()) {
            tank.setX(boundaries.getX());
        }
        
        // Check right boundary
        if (tankX + tankWidth > boundaries.getX() + boundaries.getWidth()) {
            tank.setX(boundaries.getX() + boundaries.getWidth() - tankWidth);
        }
        
        // Check top boundary
        if (tankY < boundaries.getY()) {
            tank.setY(boundaries.getY());
        }
        
        // Check bottom boundary
        if (tankY + tankHeight > boundaries.getY() + boundaries.getHeight()) {
            tank.setY(boundaries.getY() + boundaries.getHeight() - tankHeight);
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * 
     * @param entity1 First entity
     * @param entity2 Second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int width1 = entity1.getWidth();
        int height1 = entity1.getHeight();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int width2 = entity2.getWidth();
        int height2 = entity2.getHeight();
        
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
    
    /**
     * Determines if a bullet is out of map boundaries.
     * 
     * @param bullet The bullet to check
     * @param boundaries Map boundaries
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map.Rectangle boundaries) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX < boundaries.getX() ||
               bulletX > boundaries.getX() + boundaries.getWidth() ||
               bulletY < boundaries.getY() ||
               bulletY > boundaries.getY() + boundaries.getHeight();
    }
    
    /**
     * Interface for game entities that can be checked for collision.
     */
    private interface GameEntity {
        int getX();
        int getY();
        int getWidth();
        int getHeight();
    }
}