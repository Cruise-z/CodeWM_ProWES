/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and ensures
     * bullets stay within map boundaries.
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
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is within map boundaries
            if (!bullet.isWithinBounds(map)) {
                // Remove bullet that went out of bounds
                // In a real implementation, this would involve bullet lifecycle management
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(25); // Apply damage to player
                    // In a real implementation, remove the bullet here
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(25); // Apply damage to enemy
                        // In a real implementation, remove the bullet here
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two rectangular objects are colliding.
     * 
     * @param bullet the bullet to check
     * @param tank the tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple rectangle collision detection
        int bulletLeft = bullet.getX();
        int bulletRight = bullet.getX() + bullet.getWidth();
        int bulletTop = bullet.getY();
        int bulletBottom = bullet.getY() + bullet.getHeight();
        
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + 50; // Assuming tank width is 50
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + 50; // Assuming tank height is 50
        
        return bulletLeft < tankRight &&
               bulletRight > tankLeft &&
               bulletTop < tankBottom &&
               bulletBottom > tankTop;
    }
}