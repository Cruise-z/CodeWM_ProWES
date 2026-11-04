/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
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
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet after collision
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet after collision
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet if out of bounds
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a size
        // For simplicity, we'll assume a fixed size of 20x20 for tanks and bullets
        int size = 20;
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        return x1 < x2 + size && x1 + size > x2 && y1 < y2 + size && y1 + size > y2;
    }
}