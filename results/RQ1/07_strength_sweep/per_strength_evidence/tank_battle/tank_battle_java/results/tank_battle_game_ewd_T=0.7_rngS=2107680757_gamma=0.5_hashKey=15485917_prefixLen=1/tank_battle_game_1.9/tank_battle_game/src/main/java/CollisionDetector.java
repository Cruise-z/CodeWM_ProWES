/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates game state accordingly.
     * This method checks for collisions between bullets and tanks, and handles
     * the appropriate game responses such as damage and score updates.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, bullet);
                    break; // Break inner loop since bullet is removed
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        // Assuming both entities have getX(), getY(), and getSize() methods
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int size1 = entity1.getSize();
        
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        int size2 = entity2.getSize();
        
        // Check if rectangles overlap
        return (x1 < x2 + size2 &&
                x1 + size1 > x2 &&
                y1 < y2 + size2 &&
                y1 + size1 > y2);
    }
    
    /**
     * Removes a bullet from the game.
     * This method removes the specified bullet from the game's bullet array.
     *
     * @param game the current game instance
     * @param bullet the bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // This is a simplified removal - in a real implementation,
        // we might want to mark the bullet as inactive instead of actually removing it
        // to avoid array shifting issues
        
        // Get current bullets
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array without the specified bullet
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int newIndex = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[newIndex++] = b;
            }
        }
        
        // Update game bullets array
        game.setBullets(newBullets);
    }
}