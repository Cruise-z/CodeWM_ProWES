/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
     *
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of active bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Check collisions between bullets and tanks (both player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet
                removeBullet(bullets, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (checkCollision(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet
                    removeBullet(bullets, bullet);
                    break;
                }
            }
        }
        
        // Check if bullets go off-screen
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null && bullets[i].isOffScreen(map)) {
                // Remove off-screen bullet
                bullets[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities (tank or bullet) collide.
     * 
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities collide, false otherwise
     */
    private boolean checkCollision(GameEntity entity1, GameEntity entity2) {
        // Get bounding rectangles for both entities
        java.awt.Rectangle rect1 = new java.awt.Rectangle(
            entity1.getX(), 
            entity1.getY(), 
            entity1.getWidth(), 
            entity1.getHeight()
        );
        
        java.awt.Rectangle rect2 = new java.awt.Rectangle(
            entity2.getX(), 
            entity2.getY(), 
            entity2.getWidth(), 
            entity2.getHeight()
        );
        
        // Check if rectangles intersect
        return rect1.intersects(rect2);
    }
    
    /**
     * Removes a bullet from the bullets array.
     * 
     * @param bullets array of bullets
     * @param bullet bullet to remove
     */
    private void removeBullet(Bullet[] bullets, Bullet bullet) {
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] == bullet) {
                bullets[i] = null;
                break;
            }
        }
    }
}