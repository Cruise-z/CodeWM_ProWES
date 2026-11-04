/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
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
        
        // Get map boundaries
        java.awt.Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check if bullet is outside map boundaries
                if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                    // Remove bullet from array (mark as null)
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with player tank
                if (isColliding(player, bullet)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && isColliding(enemy, bullet)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        // Remove bullet
                        bullets[i] = null;
                        break; // Break after first hit to avoid multiple hits
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, this uses a basic point-in-rectangle collision check.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: check if bullet position is within tank bounds
        // For this simplified implementation, assume tank is represented by a point
        // and bullet is also represented by a point
        return (tank.getX() == bullet.getX()) && (tank.getY() == bullet.getY());
    }
}