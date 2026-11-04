/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets currently in play
     * @param map the game map with boundaries
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collision between player tank and map boundaries
        checkTankMapCollision(player, map);
        
        // Check collision between enemy tanks and map boundaries
        for (Tank enemy : enemies) {
            checkTankMapCollision(enemy, map);
        }
        
        // Check collision between bullets and map boundaries
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                checkBulletMapCollision(bullet, map);
            }
        }
        
        // Check collision between player tank and enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                checkTankCollision(player, enemy);
            }
        }
        
        // Check collision between enemy tanks and each other
        for (int i = 0; i < enemies.length; i++) {
            for (int j = i + 1; j < enemies.length; j++) {
                if (enemies[i] != null && enemies[j] != null) {
                    checkTankCollision(enemies[i], enemies[j]);
                }
            }
        }
        
        // Check collision between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                // Check collision with player tank
                if (player != null) {
                    checkBulletTankCollision(bullet, player);
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        checkBulletTankCollision(bullet, enemy);
                    }
                }
            }
        }
    }
    
    /**
     * Check if a tank collides with the map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankMapCollision(Tank tank, Map map) {
        if (tank == null) {
            return;
        }
        
        Map.Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Check if tank is outside the map boundaries
        if (tankX < boundaries.getX() || 
            tankY < boundaries.getY() || 
            tankX + tankWidth > boundaries.getX() + boundaries.getWidth() || 
            tankY + tankHeight > boundaries.getY() + boundaries.getHeight()) {
            // Handle collision with map boundaries
            // For example, stop tank movement or reduce health
            // Implementation depends on game requirements
        }
    }
    
    /**
     * Check if a bullet collides with the map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     */
    private void checkBulletMapCollision(Bullet bullet, Map map) {
        if (bullet == null) {
            return;
        }
        
        Map.Rectangle boundaries = map.getBoundaries();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is outside the map boundaries
        if (bulletX < boundaries.getX() || 
            bulletY < boundaries.getY() || 
            bulletX > boundaries.getX() + boundaries.getWidth() || 
            bulletY > boundaries.getY() + boundaries.getHeight()) {
            // Handle bullet out of bounds
            // For example, remove bullet from game
        }
    }
    
    /**
     * Check if two tanks collide with each other.
     *
     * @param tank1 first tank
     * @param tank2 second tank
     */
    private void checkTankCollision(Tank tank1, Tank tank2) {
        if (tank1 == null || tank2 == null) {
            return;
        }
        
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();
        int tank1Width = tank1.getWidth();
        int tank1Height = tank1.getHeight();
        
        int tank2X = tank2.getX();
        int tank2Y = tank2.getY();
        int tank2Width = tank2.getWidth();
        int tank2Height = tank2.getHeight();
        
        // Check if rectangles intersect
        if (tank1X < tank2X + tank2Width &&
            tank1X + tank1Width > tank2X &&
            tank1Y < tank2Y + tank2Height &&
            tank1Y + tank1Height > tank2Y) {
            // Handle tank-tank collision
            // For example, reduce health or stop movement
        }
    }
    
    /**
     * Check if a bullet collides with a tank.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     */
    private void checkBulletTankCollision(Bullet bullet, Tank tank) {
        if (bullet == null || tank == null) {
            return;
        }
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int bulletWidth = bullet.getWidth();
        int bulletHeight = bullet.getHeight();
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Check if rectangles intersect
        if (bulletX < tankX + tankWidth &&
            bulletX + bulletWidth > tankX &&
            bulletY < tankY + tankHeight &&
            bulletY + bulletHeight > tankY) {
            // Handle bullet-tank collision
            // For example, reduce tank health or remove bullet
        }
    }
}