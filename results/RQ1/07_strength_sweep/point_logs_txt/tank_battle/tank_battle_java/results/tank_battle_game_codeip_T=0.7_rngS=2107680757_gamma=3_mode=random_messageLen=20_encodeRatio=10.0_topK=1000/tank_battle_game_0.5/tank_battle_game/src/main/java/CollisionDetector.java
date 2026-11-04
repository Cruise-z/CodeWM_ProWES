/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and removes
     * collided entities from the game world.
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
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                // Remove bullet and reduce player health
                removeBullet(game, i);
                player.setHealth(player.getHealth() - 10);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(enemy, bullet)) {
                    // Remove bullet and enemy tank
                    removeBullet(game, i);
                    enemies[j] = null;
                    break;
                }
            }
        }
        
        // Check if any tank went out of bounds
        checkOutOfBounds(player, map);
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkOutOfBounds(enemy, map);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * Simple bounding box collision detection.
     *
     * @param entity1 first entity
     * @param bullet second entity (bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet bullet) {
        // Simple collision detection: check if bullet is near tank
        int tankX = entity1.getX();
        int tankY = entity1.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define collision threshold
        final int COLLISION_THRESHOLD = 20;
        
        // Calculate distance squared to avoid sqrt calculation
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        return distanceSquared <= COLLISION_THRESHOLD * COLLISION_THRESHOLD;
    }
    
    /**
     * Removes a bullet from the game world.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets array
        Bullet[] bullets = game.getBullets();
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the removed bullet
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the removed bullet
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        // Replace reference
        game.setBullets(newBullets);
    }
    
    /**
     * Checks if a tank is out of map boundaries.
     *
     * @param tank the tank to check
     * @param map the game map
     */
    private void checkOutOfBounds(Tank tank, Map map) {
        if (tank == null) return;
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Check if tank is outside map boundaries
        if (!map.isWithinBounds(tankX, tankY)) {
            // Reduce tank health or remove tank
            tank.setHealth(tank.getHealth() - 20);
        }
    }
}