/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when bullets hit tanks or go out of bounds.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets going out of bounds.
     * This method checks each bullet against all tanks and the map boundaries.
     * 
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check each bullet for collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of bounds
            if (!isWithinBounds(bullet, mapBoundaries)) {
                // Remove bullet if it goes out of bounds
                game.removeBullet(bullet);
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Player takes damage
                player.takeDamage(25);
                // Remove the bullet
                game.removeBullet(bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Enemy takes damage
                    enemy.takeDamage(25);
                    // Remove the bullet
                    game.removeBullet(bullet);
                    break; // Break after first collision to avoid multiple hits
                }
            }
        }
    }
    
    /**
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param boundaries the map boundaries
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Rectangle boundaries) {
        return bullet.getX() >= boundaries.x && 
               bullet.getX() <= boundaries.x + boundaries.width &&
               bullet.getY() >= boundaries.y && 
               bullet.getY() <= boundaries.y + boundaries.height;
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
        // Simple bounding box collision detection
        // Assuming tank size is 20x20 pixels for collision detection
        int tankSize = 20;
        int bulletSize = 5;
        
        return bullet.getX() + bulletSize > tank.getX() &&
               bullet.getX() < tank.getX() + tankSize &&
               bullet.getY() + bulletSize > tank.getY() &&
               bullet.getY() < tank.getY() + tankSize;
    }
}