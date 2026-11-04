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
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, bullet);
                    break;
                }
            }
        }
        
        // Check if bullets are out of bounds and remove them
        for (Bullet bullet : bullets) {
            if (bullet != null && !map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                removeBullet(game, bullet);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection using distance between centers
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        int tankX = tank.getX();
        int tankY = tank.getY();
        
        // Assume a simple circular collision model with radius 10 for both entities
        int bulletRadius = 5;
        int tankRadius = 15;
        
        // Calculate distance between centers
        int dx = bulletX - tankX;
        int dy = bulletY - tankY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than sum of radii
        int radiiSum = bulletRadius + tankRadius;
        return distanceSquared <= radiiSum * radiiSum;
    }
    
    /**
     * Removes a bullet from the game.
     * 
     * @param game The game instance
     * @param bullet The bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        Bullet[] currentBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int index = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[index++] = b;
            }
        }
        
        game.setBullets(newBullets);
    }
}