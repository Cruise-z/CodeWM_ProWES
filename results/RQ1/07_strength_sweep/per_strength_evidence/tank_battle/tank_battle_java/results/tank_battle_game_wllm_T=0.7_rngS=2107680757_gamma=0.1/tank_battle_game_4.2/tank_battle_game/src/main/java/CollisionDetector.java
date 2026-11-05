/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Get map boundaries
        Rectangle mapBoundaries = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Skip null bullets
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map boundaries
            if (!isWithinBoundaries(bullet, mapBoundaries)) {
                // Remove bullet if it goes out of bounds
                bullets[i] = null;
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                // Remove bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                
                // Skip null enemies
                if (enemy == null) {
                    continue;
                }
                
                // Check if bullet collides with enemy
                if (isColliding(bullet, enemy)) {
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
     * Checks if a bullet is within the map boundaries.
     * 
     * @param bullet the bullet to check
     * @param boundaries the map boundaries
     * @return true if the bullet is within boundaries, false otherwise
     */
    private boolean isWithinBoundaries(Bullet bullet, Rectangle boundaries) {
        return bullet.getX() >= boundaries.x && 
               bullet.getX() <= boundaries.x + boundaries.width &&
               bullet.getY() >= boundaries.y && 
               bullet.getY() <= boundaries.y + boundaries.height;
    }
    
    /**
     * Checks if two game entities are colliding.
     * This simple implementation uses a basic bounding box collision check.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        return entity1.getX() < entity2.getX() + 30 &&  // Assuming 30px width for entities
               entity1.getX() + 30 > entity2.getX() &&
               entity1.getY() < entity2.getY() + 30 &&  // Assuming 30px height for entities
               entity1.getY() + 30 > entity2.getY();
    }
}