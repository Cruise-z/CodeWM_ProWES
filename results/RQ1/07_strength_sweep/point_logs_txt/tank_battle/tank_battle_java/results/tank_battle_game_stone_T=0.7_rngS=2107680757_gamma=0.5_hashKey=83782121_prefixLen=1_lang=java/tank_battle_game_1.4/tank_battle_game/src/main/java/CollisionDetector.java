/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.takeDamage(10); // Reduce player health
                // Remove the bullet
                removeBullet(game, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Reduce enemy health
                    // Remove the bullet
                    removeBullet(game, bullet);
                    break; // Break inner loop since bullet is removed
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            if (isOutOfBounds(map, bullet)) {
                // Remove the bullet
                removeBullet(game, bullet);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank is a 20x20 square for collision purposes
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + 20;
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + 20;
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX >= tankLeft && bulletX <= tankRight &&
               bulletY >= tankTop && bulletY <= tankBottom;
    }
    
    /**
     * Checks if a bullet is out of map boundaries.
     * 
     * @param map The game map
     * @param bullet The bullet to check
     * @return true if bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Map map, Bullet bullet) {
        Map.Rectangle boundaries = map.getBoundaries();
        int mapWidth = boundaries.getWidth();
        int mapHeight = boundaries.getHeight();
        
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX < 0 || bulletX > mapWidth || 
               bulletY < 0 || bulletY > mapHeight;
    }
    
    /**
     * Removes a bullet from the game.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // This is a simplified removal - in a full implementation,
        // you would need to properly manage the bullet array
        // For now, we'll leave it to the updateBullets method in Game class
        // to handle removal during the next frame
    }
}