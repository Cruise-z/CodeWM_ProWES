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
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic point-based collision detection.
     * 
     * @param entity1 First game entity (tank or bullet)
     * @param entity2 Second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Simple distance-based collision check
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Assuming tank and bullet have a radius of 10 units for collision detection
        int collisionRadius = 10;
        return distanceSquared <= collisionRadius * collisionRadius;
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic point-based collision detection.
     * 
     * @param entity1 First game entity (tank or bullet)
     * @param entity2 Second game entity (tank or bullet)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        return isColliding(entity2, entity1);
    }
}