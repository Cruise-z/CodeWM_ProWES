/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     *
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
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
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
        
        // Check if any tanks are destroyed (health <= 0)
        if (player != null && player.getHealth() <= 0) {
            // Handle player death - could trigger game over
        }
        
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            if (enemy != null && enemy.getHealth() <= 0) {
                enemies[i] = null; // Remove destroyed enemy
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This simple implementation uses bounding box collision detection.
     *
     * @param entity1 the first entity (bullet or tank)
     * @param entity2 the second entity (bullet or tank)
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY(), and getRadius() methods
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define a simple collision radius for entities
        int radius1 = entity1 instanceof Bullet ? 5 : 20; // Bullet smaller than tank
        int radius2 = entity2 instanceof Bullet ? 5 : 20;
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with sum of radii squared
        int radiiSum = radius1 + radius2;
        return distanceSquared <= radiiSum * radiiSum;
    }
}