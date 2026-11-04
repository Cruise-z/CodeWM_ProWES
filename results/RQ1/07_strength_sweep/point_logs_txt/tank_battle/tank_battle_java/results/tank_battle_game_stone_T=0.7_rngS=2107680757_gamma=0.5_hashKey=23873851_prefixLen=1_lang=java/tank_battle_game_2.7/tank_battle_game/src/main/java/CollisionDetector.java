/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * Updates the game state accordingly when collisions occur.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks (enemies and player)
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
            
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove the bullet if it goes out of bounds
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Assuming both entities have a simple rectangular shape
        // For a more precise collision, use actual bounding boxes
        int entity1X = entity1.getX();
        int entity1Y = entity1.getY();
        int entity2X = entity2.getX();
        int entity2Y = entity2.getY();
        
        // Simple distance-based collision detection
        // For a more accurate implementation, use proper rectangle intersection
        int dx = entity1X - entity2X;
        int dy = entity1Y - entity2Y;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming collision radius of 20 for both entities
        return distanceSquared < 400; // 20 * 20
    }
    
    /**
     * Overloaded method to check collision between two tanks.
     * 
     * @param tank1 first tank
     * @param tank2 second tank
     * @return true if tanks are colliding, false otherwise
     */
    private boolean isColliding(Tank tank1, Tank tank2) {
        int tank1X = tank1.getX();
        int tank1Y = tank1.getY();
        int tank2X = tank2.getX();
        int tank2Y = tank2.getY();
        
        int dx = tank1X - tank2X;
        int dy = tank1Y - tank2Y;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming collision radius of 20 for both tanks
        return distanceSquared < 400; // 20 * 20
    }
}