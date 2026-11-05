/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the game state accordingly when collisions occur.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with each enemy
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) continue;
                
                // Simple collision detection (bounding box)
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.health -= 25;
                    
                    // Remove bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    int index = 0;
                    for (int k = 0; k < bullets.length; k++) {
                        if (k != i) {
                            newBullets[index++] = bullets[k];
                        }
                    }
                    game.getBullets()[i] = null;
                    game.addBullet(null); // Placeholder for removal
                    
                    // Break inner loop since bullet is destroyed
                    break;
                }
            }
            
            // Check collision with player
            if (player != null && player.getHealth() > 0) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.health -= 25;
                    
                    // Remove bullet
                    Bullet[] newBullets = new Bullet[bullets.length - 1];
                    int index = 0;
                    for (int k = 0; k < bullets.length; k++) {
                        if (k != i) {
                            newBullets[index++] = bullets[k];
                        }
                    }
                    game.getBullets()[i] = null;
                    game.addBullet(null); // Placeholder for removal
                    
                    // Break inner loop since bullet is destroyed
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY(), and a size property
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Define a simple collision radius (could be made configurable)
        int collisionRadius = 15;
        
        // Calculate distance between centers
        double dx = x1 - x2;
        double dy = y1 - y2;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Check if distance is less than sum of radii
        return distance < collisionRadius * 2;
    }
}