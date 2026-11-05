/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game the current game state containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two rectangular objects are colliding.
     * 
     * @param obj1 first object
     * @param obj2 second object
     * @return true if the objects are colliding, false otherwise
     */
    private boolean isColliding(GameObject obj1, GameObject obj2) {
        // Get positions and dimensions
        int x1 = obj1.getX();
        int y1 = obj1.getY();
        int width1 = obj1.getWidth();
        int height1 = obj1.getHeight();
        
        int x2 = obj2.getX();
        int y2 = obj2.getY();
        int width2 = obj2.getWidth();
        int height2 = obj2.getHeight();
        
        // Check if rectangles overlap
        return x1 < x2 + width2 &&
               x1 + width1 > x2 &&
               y1 < y2 + height2 &&
               y1 + height1 > y2;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game the current game state
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // This is a simplified removal approach
        // In a more robust implementation, you might want to use a List instead
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Mark bullet as null to indicate removal
            bullets[index] = null;
        }
    }
}