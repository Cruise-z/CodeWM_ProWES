/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly based on collision events.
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
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet hits map boundary
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet when it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(player, bullet)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(enemy, bullet)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities (tank and bullet) are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple bounding box collision detection
        // Assuming tank and bullet are represented as rectangles of fixed size
        final int TANK_WIDTH = 30;
        final int TANK_HEIGHT = 30;
        final int BULLET_WIDTH = 5;
        final int BULLET_HEIGHT = 5;
        
        return (tank.getX() < bullet.getX() + BULLET_WIDTH &&
                tank.getX() + TANK_WIDTH > bullet.getX() &&
                tank.getY() < bullet.getY() + BULLET_HEIGHT &&
                tank.getY() + TANK_HEIGHT > bullet.getY());
    }
}