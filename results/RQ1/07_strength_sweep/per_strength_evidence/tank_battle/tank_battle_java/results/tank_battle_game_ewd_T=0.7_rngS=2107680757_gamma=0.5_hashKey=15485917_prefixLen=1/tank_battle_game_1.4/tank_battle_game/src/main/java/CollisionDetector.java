/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates game state accordingly.
     * This method checks for collisions between bullets and tanks, and handles
     * the appropriate responses such as damage to tanks and removal of bullets.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.takeDamage(10); // Apply damage to player
                // Remove the bullet since it hit something
                game.removeBullet(i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || !enemy.isAlive()) continue;
                
                if (isColliding(enemy, bullet)) {
                    enemy.takeDamage(10); // Apply damage to enemy
                    // Remove the bullet since it hit something
                    game.removeBullet(i);
                    break; // Move to next bullet after handling this collision
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple distance-based collision detection
        int dx = entity1.getX() - entity2.getX();
        int dy = entity1.getY() - entity2.getY();
        int distanceSquared = dx * dx + dy * dy;
        
        // Use a simple radius comparison for collision detection
        // Assuming both entities have a radius of 15 for collision detection
        return distanceSquared <= 900; // 30^2 = 900
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Reuse the other method by swapping parameters
        return isColliding(entity2, entity1);
    }
}