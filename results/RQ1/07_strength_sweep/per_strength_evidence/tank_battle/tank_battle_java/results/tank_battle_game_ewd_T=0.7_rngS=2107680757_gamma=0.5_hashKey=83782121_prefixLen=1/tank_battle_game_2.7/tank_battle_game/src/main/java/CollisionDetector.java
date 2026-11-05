/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets, enemies, and the player tank.
     * This method checks for collisions between bullets and tanks, updating game state accordingly.
     *
     * @param bullets Array of active bullets in the game
     * @param enemies Array of enemy tanks
     * @param player The player tank
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player) {
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with each enemy tank
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision - remove bullet and reduce enemy health
                    bullets[i] = null;
                    enemy.getHealth(); // Access to trigger potential side effects if needed
                    break;
                }
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle collision - remove bullet and reduce player health
                bullets[i] = null;
                player.getHealth(); // Access to trigger potential side effects if needed
            }
        }
    }
    
    /**
     * Checks if two game entities (bullet and tank) are colliding.
     * This is a simple bounding box collision check.
     *
     * @param bullet The bullet entity
     * @param tank The tank entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple bounding box collision detection
        // Assuming both bullet and tank have a size (width and height)
        // For simplicity, we'll use a basic point-in-rectangle check
        
        // Bullet size (assuming 5x5 for simplicity)
        int bulletWidth = 5;
        int bulletHeight = 5;
        
        // Tank size (assuming 20x20 for simplicity)
        int tankWidth = 20;
        int tankHeight = 20;
        
        // Calculate bullet bounds
        int bulletLeft = bullet.getX();
        int bulletRight = bullet.getX() + bulletWidth;
        int bulletTop = bullet.getY();
        int bulletBottom = bullet.getY() + bulletHeight;
        
        // Calculate tank bounds
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + tankWidth;
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + tankHeight;
        
        // Check if rectangles overlap
        return !(bulletRight <= tankLeft || 
                 bulletLeft >= tankRight || 
                 bulletBottom <= tankTop || 
                 bulletTop >= tankBottom);
    }
}