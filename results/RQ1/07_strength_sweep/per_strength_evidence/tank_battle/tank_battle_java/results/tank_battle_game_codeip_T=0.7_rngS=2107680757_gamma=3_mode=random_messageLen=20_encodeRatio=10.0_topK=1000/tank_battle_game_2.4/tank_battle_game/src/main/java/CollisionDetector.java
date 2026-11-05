/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating the game state accordingly.
     * 
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && player.isAlive()) {
                if (isColliding(bullet, player)) {
                    player.takeDamage(10); // Apply damage to player
                    // Remove the bullet after collision
                    removeBullet(bullet, bullets);
                    continue;
                }
            }
            
            // Check collisions with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(bullet, enemy)) {
                        enemy.takeDamage(10); // Apply damage to enemy
                        // Remove the bullet after collision
                        removeBullet(bullet, bullets);
                        break; // Break to avoid multiple hits on same bullet
                    }
                }
            }
        }
        
        // Check if any enemy tank collides with the player
        if (player != null && player.isAlive()) {
            for (Tank enemy : enemies) {
                if (enemy != null && enemy.isAlive()) {
                    if (isColliding(player, enemy)) {
                        player.takeDamage(20); // Player takes damage on collision
                        enemy.takeDamage(20); // Enemy also takes damage on collision
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple circle-based collision detection
        // Assuming both entities have x, y coordinates and a radius
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with sum of radii squared (assuming radius of 10 for simplicity)
        int radiusSum = 10 + 10; // 10 for each entity
        int radiusSumSquared = radiusSum * radiusSum;
        
        return distanceSquared <= radiusSumSquared;
    }
    
    /**
     * Removes a bullet from the bullets array.
     * 
     * @param bullet the bullet to remove
     * @param bullets the array of bullets
     */
    private void removeBullet(Bullet bullet, Bullet[] bullets) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}