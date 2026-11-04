/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and removes bullets that have collided or gone out of bounds.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check collision with map boundaries
            if (isOutOfBounds(bullet, map)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.takeDamage(25);
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.takeDamage(25);
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Check if a bullet is out of map boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if the bullet is out of bounds, false otherwise
     */
    private boolean isOutOfBounds(Bullet bullet, Map map) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int mapWidth = map.getWidth();
        int mapHeight = map.getHeight();
        
        return bulletX < 0 || bulletX > mapWidth || bulletY < 0 || bulletY > mapHeight;
    }
    
    /**
     * Check if a bullet and a tank are colliding.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletSize = bullet.getSize();
        
        // Simple bounding box collision detection
        return bulletX >= tankX && 
               bulletX <= tankX + 30 && 
               bulletY >= tankY && 
               bulletY <= tankY + 30;
    }
}