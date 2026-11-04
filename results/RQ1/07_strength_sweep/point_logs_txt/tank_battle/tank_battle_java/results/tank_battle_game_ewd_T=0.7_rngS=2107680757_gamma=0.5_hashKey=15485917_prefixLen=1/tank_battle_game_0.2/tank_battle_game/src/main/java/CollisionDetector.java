/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly by removing collided bullets and reducing tank health.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Get map boundaries
        Map.Rectangle boundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map boundaries
            if (isOutOfBoundaries(bullet, boundaries)) {
                // Remove bullet if it's out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.takeDamage(bullet.getDamage());
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.takeDamage(bullet.getDamage());
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is out of the map boundaries.
     *
     * @param bullet the bullet to check
     * @param boundaries the map boundaries
     * @return true if the bullet is out of boundaries, false otherwise
     */
    private boolean isOutOfBoundaries(Bullet bullet, Map.Rectangle boundaries) {
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX < boundaries.getX() || 
               bulletX > boundaries.getX() + boundaries.getWidth() ||
               bulletY < boundaries.getY() || 
               bulletY > boundaries.getY() + boundaries.getHeight();
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simplified collision detection using bounding boxes
        // Assuming tank size is 20x20 pixels
        int tankSize = 20;
        int bulletSize = 5;
        
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return bulletX >= tankX && 
               bulletX <= tankX + tankSize &&
               bulletY >= tankY && 
               bulletY <= tankY + tankSize;
    }
}