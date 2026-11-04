/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * It implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * 
     * @param game the game instance containing all entities to check for collisions
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between player and enemies
        for (Tank enemy : enemies) {
            if (enemy != null && player != null) {
                if (isColliding(player, enemy)) {
                    // Handle player-enemy collision
                    player.takeDamage(10);
                    enemy.takeDamage(10);
                }
            }
        }
        
        // Check collisions between bullets and enemies
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                for (Tank enemy : enemies) {
                    if (enemy != null) {
                        if (isColliding(bullet, enemy)) {
                            // Handle bullet-enemy collision
                            enemy.takeDamage(25);
                            // Remove the bullet
                            bullets[i] = null;
                            // Update score
                            game.getScoreBoard().updateScore(10);
                            break;
                        }
                    }
                }
            }
        }
        
        // Check collisions between bullets and player
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null && player != null) {
                if (isColliding(bullet, player)) {
                    // Handle bullet-player collision
                    player.takeDamage(15);
                    // Remove the bullet
                    bullets[i] = null;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                Rectangle boundaries = map.getBoundaries();
                if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                    // Remove bullet if it goes out of bounds
                    bullets[i] = null;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple circle-based collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a radius of 20 for collision detection
        int radius1 = 20;
        int radius2 = 20;
        
        // Calculate distance between centers
        int dx = x1 - x2;
        int dy = y1 - y2;
        int distanceSquared = dx * dx + dy * dy;
        int radiusSum = radius1 + radius2;
        
        return distanceSquared <= radiusSum * radiusSum;
    }
}