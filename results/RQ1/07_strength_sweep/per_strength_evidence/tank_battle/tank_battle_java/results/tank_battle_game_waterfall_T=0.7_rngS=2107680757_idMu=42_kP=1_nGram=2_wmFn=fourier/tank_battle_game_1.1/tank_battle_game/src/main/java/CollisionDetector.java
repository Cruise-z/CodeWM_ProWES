/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions for each bullet
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                
                // Check if bullet hits map boundaries
                if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null && player.getHealth() > 0) {
                    if (isColliding(bullet, player)) {
                        // Reduce player health
                        player.setHealth(player.getHealth() - 1);
                        // Remove bullet
                        bullets[i] = null;
                        continue;
                    }
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(bullet, enemy)) {
                            // Reduce enemy health
                            enemy.setHealth(enemy.getHealth() - 1);
                            // Remove bullet
                            bullets[i] = null;
                            break;
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision check.
     *
     * @param entity1 first game entity
     * @param entity2 second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY() methods and a size
        // For simplicity, we'll assume a fixed size of 20x20 for tanks and bullets
        final int ENTITY_SIZE = 20;
        
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        return (x1 < x2 + ENTITY_SIZE &&
                x1 + ENTITY_SIZE > x2 &&
                y1 < y2 + ENTITY_SIZE &&
                y1 + ENTITY_SIZE > y2);
    }
}