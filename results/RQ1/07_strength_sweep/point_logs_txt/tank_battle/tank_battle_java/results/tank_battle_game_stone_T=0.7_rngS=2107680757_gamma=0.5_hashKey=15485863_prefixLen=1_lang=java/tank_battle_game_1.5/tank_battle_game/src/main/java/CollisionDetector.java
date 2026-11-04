/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles the appropriate responses.
     * 
     * @param game the game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between player and enemies
        if (player != null) {
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(player, enemy)) {
                    // Handle player-enemy collision
                    player.takeDamage(10);
                    enemy.takeDamage(10);
                }
            }
            
            // Check collisions between player bullets and enemies
            for (int i = 0; i < bullets.length; i++) {
                Bullet bullet = bullets[i];
                if (bullet != null) {
                    for (Tank enemy : enemies) {
                        if (enemy != null && isColliding(bullet, enemy)) {
                            // Handle bullet-enemy collision
                            enemy.takeDamage(20);
                            bullets[i] = null; // Remove bullet
                            break;
                        }
                    }
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                if (!map.isWithinBounds(bullet.getX(), bullet.getY())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
        
        // Check collisions between enemies and map boundaries
        for (Tank enemy : enemies) {
            if (enemy != null) {
                // Simple boundary check for enemies
                if (!map.isWithinBounds(enemy.getX(), enemy.getY())) {
                    // Move enemy back to valid position
                    enemy.setPosition(100, 100);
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
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
}