/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * Checks collisions between bullets and tanks, and updates game state accordingly.
     *
     * @param game the current game instance containing all entities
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
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, i);
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * For simplicity, uses a basic bounding box collision detection.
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
        
        // Assume both entities are 10x10 units for collision detection
        int size = 10;
        
        return (x1 < x2 + size && x1 + size > x2 && 
                y1 < y2 + size && y1 + size > y2);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     *
     * @param game the current game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets array
        Bullet[] bullets = game.getBullets();
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        // Replace the bullets array
        game.setBullets(newBullets);
    }
}