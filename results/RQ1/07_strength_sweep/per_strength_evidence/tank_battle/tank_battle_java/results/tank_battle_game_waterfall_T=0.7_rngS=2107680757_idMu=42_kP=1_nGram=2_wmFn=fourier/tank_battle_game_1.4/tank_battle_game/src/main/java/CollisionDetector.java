/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as boundary collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for bullet-tank collisions and bullet boundary collisions.
     * 
     * @param game the current game instance containing all entities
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
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.getHealth() > 0) {
                if (isColliding(player, bullet)) {
                    player.takeDamage(1);
                    bullets[i] = null;
                    continue;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.getHealth() > 0) {
                    if (isColliding(enemy, bullet)) {
                        enemy.takeDamage(1);
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities (tank and bullet) are colliding.
     * 
     * @param tank the tank entity
     * @param bullet the bullet entity
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection based on distance
        // Calculate distance between tank and bullet centers
        int tankCenterX = tank.getX();
        int tankCenterY = tank.getY();
        int bulletCenterX = bullet.getX();
        int bulletCenterY = bullet.getY();
        
        // For simplicity, assume tank size is 20x20 pixels
        // And bullet size is 5x5 pixels
        int tankSize = 20;
        int bulletSize = 5;
        
        // Calculate the distance between centers
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if distance is less than sum of half sizes
        return distance < (tankSize / 2.0 + bulletSize / 2.0);
    }
}