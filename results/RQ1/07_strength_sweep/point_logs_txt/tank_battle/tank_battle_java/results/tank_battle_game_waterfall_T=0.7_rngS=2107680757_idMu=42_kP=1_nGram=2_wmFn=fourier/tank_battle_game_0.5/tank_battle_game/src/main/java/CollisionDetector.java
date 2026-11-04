/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and ensures
     * bullets don't go out of map boundaries.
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
        Rectangle mapBounds = map.getBoundaries();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check if bullet is out of map bounds
            if (!mapBounds.contains(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                // This is handled by the removeDeadBullets method in Game class
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                // This would typically be handled by the Game class
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    // This would typically be handled by the Game class
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods
        // and some notion of size (width/height)
        
        // For simplicity, we'll assume a fixed size for tanks and bullets
        // In a real implementation, these values might be configurable
        
        // Define collision area (simple square around center)
        int entity1Width = 30; // Assume tank width
        int entity1Height = 30; // Assume tank height
        int entity2Width = 10; // Assume bullet width
        int entity2Height = 10; // Assume bullet height
        
        // Calculate bounding boxes
        int entity1Left = entity1.getX() - entity1Width / 2;
        int entity1Right = entity1.getX() + entity1Width / 2;
        int entity1Top = entity1.getY() - entity1Height / 2;
        int entity1Bottom = entity1.getY() + entity1Height / 2;
        
        int entity2Left = entity2.getX() - entity2Width / 2;
        int entity2Right = entity2.getX() + entity2Width / 2;
        int entity2Top = entity2.getY() - entity2Height / 2;
        int entity2Bottom = entity2.getY() + entity2Height / 2;
        
        // Check for overlap
        return entity1Left < entity2Right &&
               entity1Right > entity2Left &&
               entity1Top < entity2Bottom &&
               entity1Bottom > entity2Top;
    }
}