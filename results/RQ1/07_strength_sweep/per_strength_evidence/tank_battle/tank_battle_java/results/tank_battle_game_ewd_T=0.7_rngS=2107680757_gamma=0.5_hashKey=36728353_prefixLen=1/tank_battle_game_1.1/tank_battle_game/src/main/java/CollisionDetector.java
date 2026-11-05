/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and removes bullets that collide with map boundaries.
     *
     * @param game the Game instance containing all game entities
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
            if (!player.isDestroyed() && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && !enemy.isDestroyed() && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds and remove them
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletSize = bullet.getSize();
        int tankSize = 20; // Assuming tank size is 20x20 for collision detection
        
        return (bulletX < tankX + tankSize &&
                bulletX + bulletSize > tankX &&
                bulletY < tankY + tankSize &&
                bulletY + bulletSize > tankY);
    }
}