/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly based on collision results.
     *
     * @param game the current game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game components
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null) continue;
                
                if (isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check if bullets go out of map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                // Remove the bullet if it goes out of bounds
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic distance-based collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple collision detection using distance between centers
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Assuming both entities have a radius of 10 for collision detection
        return distance < 20;
    }
    
    /**
     * Overloaded method to check collision between two tanks.
     * Uses the same logic as collision with bullet.
     *
     * @param entity1 first tank to check
     * @param entity2 second tank to check
     * @return true if tanks are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Tank entity2) {
        // Simple collision detection using distance between centers
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Assuming both tanks have a radius of 10 for collision detection
        return distance < 20;
    }
}