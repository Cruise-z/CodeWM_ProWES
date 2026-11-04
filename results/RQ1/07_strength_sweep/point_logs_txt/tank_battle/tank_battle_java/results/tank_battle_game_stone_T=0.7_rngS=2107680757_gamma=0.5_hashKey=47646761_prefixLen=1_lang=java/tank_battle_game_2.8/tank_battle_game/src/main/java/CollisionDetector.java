/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks for collisions between all active bullets and all tanks
     * (both player and enemies), and updates the game state accordingly.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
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
            if (isColliding(player, bullet)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break; // Move to next bullet after hit
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet that went out of bounds
            }
        }
    }
    
    /**
     * Checks if two game entities (tank and bullet) are colliding.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if they are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank is represented as a point (center) with some radius
        // For simplicity, we'll consider a small area around tank center as collision zone
        int tankCenterX = tank.getX();
        int tankCenterY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Simple distance-based collision check
        int dx = tankCenterX - bulletX;
        int dy = tankCenterY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assume tank has a radius of 20 for collision detection
        int collisionRadius = 20;
        int collisionRadiusSquared = collisionRadius * collisionRadius;
        
        return distanceSquared <= collisionRadiusSquared;
    }
}