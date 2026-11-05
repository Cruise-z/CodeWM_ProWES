/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between the player tank, enemy tanks,
     * bullets, and the game map boundaries.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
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
     * Checks if a tank collides with the map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankMapCollision(Tank tank, Map map) {
        if (tank == null || map == null) {
            return;
        }
        
        Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = tank.getWidth();
        int tankHeight = tank.getHeight();
        
        // Check if tank is outside map boundaries
        if (tankX < boundaries.x || 
            tankY < boundaries.y || 
            tankX + tankWidth > boundaries.x + boundaries.width || 
            tankY + tankHeight > boundaries.y + boundaries.height) {
            
            // Handle boundary collision (e.g., stop tank movement)
            // For simplicity, we just reduce tank health
            tank.setHealth(tank.getHealth() - 10);
        }
    }
    
    /**
     * Checks if a bullet collides with the map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     */
    private void checkBulletMapCollision(Bullet bullet, Map map) {
        if (bullet == null || map == null) {
            return;
        }
        
        Rectangle boundaries = map.getBoundaries();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is outside map boundaries
        if (bulletX < boundaries.x || 
            bulletY < boundaries.y || 
            bulletX > boundaries.x + boundaries.width || 
            bulletY > boundaries.y + boundaries.height) {
            
            // Handle boundary collision (e.g., remove bullet)
            // For simplicity, we just set bullet to null
            // In practice, this might be handled by removing from bullets array
        }
    }
    
    /**
     * Checks if two tanks collide with each other.
     *
     * @param tank1 the first tank
     * @param tank2 the second tank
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
            
            // Handle tank collision (e.g., reduce health)
            tank1.setHealth(tank1.getHealth() - 20);
            tank2.setHealth(tank2.getHealth() - 20);
        }
    }
    
    /**
     * Checks if a bullet collides with a tank.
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
            
            // Handle bullet-tank collision (e.g., reduce tank health)
            tank.setHealth(tank.getHealth() - 30);
            
            // Remove the bullet (in practice, this might be handled by removing from bullets array)
            // For now, we just return without action as the bullet reference remains
        }
    }
}