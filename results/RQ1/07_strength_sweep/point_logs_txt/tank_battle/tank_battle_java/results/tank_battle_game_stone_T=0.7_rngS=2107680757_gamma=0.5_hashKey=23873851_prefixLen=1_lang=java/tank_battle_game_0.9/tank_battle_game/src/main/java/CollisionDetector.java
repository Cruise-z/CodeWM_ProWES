/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check if bullet is out of map boundaries
            if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Remove the bullet
                bullets[i] = null;
            }
        }
        
        // Clean up null references in bullets array
        cleanUpBullets(game);
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 First entity to check
     * @param entity2 Second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods
        // and some notion of size (e.g., width and height)
        // For simplicity, we'll assume a fixed size for tanks and bullets
        
        // Define a small collision radius for simplicity
        final int COLLISION_RADIUS = 10;
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        
        // Compare with squared collision radius to avoid sqrt calculation
        return distanceSquared <= COLLISION_RADIUS * COLLISION_RADIUS;
    }
    
    /**
     * Cleans up the bullets array by removing null references.
     * 
     * @param game The game instance containing the bullets array
     */
    private void cleanUpBullets(Game game) {
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length];
        int index = 0;
        
        for (Bullet bullet : bullets) {
            if (bullet != null) {
                newBullets[index++] = bullet;
            }
        }
        
        // Shrink array if needed
        if (index < newBullets.length) {
            Bullet[] trimmedBullets = new Bullet[index];
            System.arraycopy(newBullets, 0, trimmedBullets, 0, index);
            game.setBullets(trimmedBullets);
        } else {
            game.setBullets(newBullets);
        }
    }
}