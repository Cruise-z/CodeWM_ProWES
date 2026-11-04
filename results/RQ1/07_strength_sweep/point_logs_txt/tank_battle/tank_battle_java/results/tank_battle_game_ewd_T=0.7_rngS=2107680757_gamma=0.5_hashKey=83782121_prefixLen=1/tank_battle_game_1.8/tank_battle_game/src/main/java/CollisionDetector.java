/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, and updates game state accordingly.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks in the game.
     * Updates tank health and removes collided bullets.
     *
     * @param game The current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and player tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check if bullet hits player
                if (isColliding(player, bullet)) {
                    player.setHealth(player.getHealth() - 10); // Reduce player health
                    bullets[i] = null; // Remove bullet
                }
                
                // Check if bullet hits any enemy
                for (int j = 0; j < enemies.length; j++) {
                    Tank enemy = enemies[j];
                    if (enemy != null && enemy.getHealth() > 0) {
                        if (isColliding(enemy, bullet)) {
                            enemy.setHealth(enemy.getHealth() - 10); // Reduce enemy health
                            bullets[i] = null; // Remove bullet
                            break; // Break to avoid multiple hits on same bullet
                        }
                    }
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple rectangular collision detection.
     *
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int size1 = entity1.getSize();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int size2 = entity2.getSize();
        
        // Simple axis-aligned bounding box collision
        return x1 < x2 + size2 &&
               x1 + size1 > x2 &&
               y1 < y2 + size2 &&
               y1 + size1 > y2;
    }
}