/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and removes collided entities.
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
                // Remove bullet and reduce player health
                removeBullet(game, i);
                player.setHealth(player.getHealth() - 10);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Remove bullet and enemy tank
                    removeBullet(game, i);
                    enemies[j] = null;
                    game.getScoreBoard().updateScore(100); // Award points for destroying enemy
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a fixed size for collision detection
        // In a real implementation, these would be configurable
        int entity1Width = 50;
        int entity1Height = 50;
        int entity2Width = 50;
        int entity2Height = 50;
        
        return x1 < x2 + entity2Width &&
               x1 + entity1Width > x2 &&
               y1 < y2 + entity2Height &&
               y1 + entity1Height > y2;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the game instance
     * @param bulletIndex the index of the bullet to remove
     */
    private void removeBullet(Game game, int bulletIndex) {
        Bullet[] bullets = game.getBullets();
        
        // Create new array without the bullet at bulletIndex
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        for (int i = 0; i < bullets.length; i++) {
            if (i != bulletIndex) {
                newBullets[newIndex++] = bullets[i];
            }
        }
        
        // Replace reference
        game.setBullets(newBullets);
    }
}