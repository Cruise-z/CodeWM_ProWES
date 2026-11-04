/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and removes bullets that collide with map boundaries.
     *
     * @param game the Game instance containing all game entities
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
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (!player.isDestroyed() && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                bullets[i] = null; // Remove bullet
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && !enemy.isDestroyed() && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bullets[i] = null; // Remove bullet
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds and remove them
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && !map.isInBounds(bullet.getX(), bullet.getY())) {
                bullets[i] = null; // Remove bullet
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
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple bounding box collision detection
        int entity1X = entity1.getX();
        int entity1Y = entity1.getY();
        int entity2X = entity2.getX();
        int entity2Y = entity2.getY();
        int bulletSize = entity1.getSize();
        int tankSize = 20; // Assuming tank size is 20x20
        
        return (entity1X < entity2X + tankSize &&
                entity1X + bulletSize > entity2X &&
                entity1Y < entity2Y + tankSize &&
                entity1Y + bulletSize > entity2Y);
    }
}