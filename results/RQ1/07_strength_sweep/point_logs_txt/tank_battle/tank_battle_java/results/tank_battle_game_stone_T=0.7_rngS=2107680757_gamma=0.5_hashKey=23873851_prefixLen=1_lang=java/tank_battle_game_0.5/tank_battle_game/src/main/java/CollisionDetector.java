/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and removes
     * collided entities from the game.
     *
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Remove bullet and reduce player health
                game.removeBullet(i);
                player.takeDamage(10);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Remove bullet and enemy tank
                    game.removeBullet(i);
                    enemies[j] = null;
                    game.increaseScore(100);
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple point-based collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple point collision - check if same coordinates
        return entity1.getX() == entity2.getX() && entity1.getY() == entity2.getY();
    }
}

/**
 * GameEntity interface representing entities that can participate in collision detection.
 */
interface GameEntity {
    /**
     * Gets the x coordinate of the entity.
     *
     * @return x coordinate
     */
    int getX();
    
    /**
     * Gets the y coordinate of the entity.
     *
     * @return y coordinate
     */
    int getY();
}