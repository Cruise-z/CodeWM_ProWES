/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check bullet collisions with tanks and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null || !bullet.isActive()) {
                continue;
            }
            
            int bulletX = bullet.getX();
            int bulletY = bullet.getY();
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bulletX, bulletY)) {
                bullet.deactivate();
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.takeDamage(25);
                bullet.deactivate();
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.takeDamage(25);
                    bullet.deactivate();
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, this uses a basic point-in-box collision detection.
     * 
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels for collision checking
        int tankSize = 30;
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        return (bulletX >= tankX && bulletX <= tankX + tankSize &&
                bulletY >= tankY && bulletY <= tankY + tankSize);
    }
}