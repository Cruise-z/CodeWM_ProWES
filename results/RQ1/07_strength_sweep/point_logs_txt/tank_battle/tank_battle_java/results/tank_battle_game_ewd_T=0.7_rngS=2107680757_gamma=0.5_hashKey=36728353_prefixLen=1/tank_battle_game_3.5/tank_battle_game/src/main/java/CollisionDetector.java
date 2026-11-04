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
        checkTankTankCollision(player, enemies);
        
        // Check collision between bullets and tanks
        checkBulletTankCollision(bullets, player, enemies);
    }
    
    /**
     * Checks if a tank collides with the map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkTankMapCollision(Tank tank, Map map) {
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
            // Handle boundary collision (e.g., stop movement, reduce health)
            // For now, we just print a message
            System.out.println("Tank hit map boundary");
        }
    }
    
    /**
     * Checks if a bullet collides with the map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     */
    private void checkBulletMapCollision(Bullet bullet, Map map) {
        Map.Rectangle boundaries = map.getBoundaries();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Check if bullet is outside the map boundaries
        if (bulletX < boundaries.getX() || 
            bulletY < boundaries.getY() || 
            bulletX > boundaries.getX() + boundaries.getWidth() || 
            bulletY > boundaries.getY() + boundaries.getHeight()) {
            // Handle boundary collision (e.g., remove bullet from game)
            // For now, we just print a message
            System.out.println("Bullet hit map boundary");
        }
    }
    
    /**
     * Checks for collisions between tanks.
     *
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkTankTankCollision(Tank player, Tank[] enemies) {
        // Check collision between player and each enemy
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle tank-tank collision
                System.out.println("Tank collided with enemy tank");
            }
        }
    }
    
    /**
     * Checks for collisions between bullets and tanks.
     *
     * @param bullets array of bullets
     * @param player the player's tank
     * @param enemies array of enemy tanks
     */
    private void checkBulletTankCollision(Bullet[] bullets, Tank player, Tank[] enemies) {
        // Check collision between bullets and player
        for (Bullet bullet : bullets) {
            if (bullet != null && isColliding(bullet, player)) {
                // Handle bullet-player collision
                System.out.println("Bullet hit player tank");
                player.setHealth(player.getHealth() - 10);
            }
        }
        
        // Check collision between bullets and enemies
        for (Tank enemy : enemies) {
            for (Bullet bullet : bullets) {
                if (bullet != null && isColliding(bullet, enemy)) {
                    // Handle bullet-enemy collision
                    System.out.println("Bullet hit enemy tank");
                    enemy.setHealth(enemy.getHealth() - 10);
                }
            }
        }
    }
    
    /**
     * Determines if two game entities are colliding.
     * Uses axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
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
     * Interface for game entities that can be checked for collision.
     */
    private interface GameEntity {
        int getX();
        int getY();
        int getWidth();
        int getHeight();
    }
}