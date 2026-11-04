/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, as well as
     * bullets and map boundaries.
     *
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks/enemies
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
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if the entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a size of 20x20 for collision detection
        int size1 = 20;
        int size2 = 20;
        
        return x1 < x2 + size2 &&
               x1 + size1 > x2 &&
               y1 < y2 + size2 &&
               y1 + size1 > y2;
    }
}