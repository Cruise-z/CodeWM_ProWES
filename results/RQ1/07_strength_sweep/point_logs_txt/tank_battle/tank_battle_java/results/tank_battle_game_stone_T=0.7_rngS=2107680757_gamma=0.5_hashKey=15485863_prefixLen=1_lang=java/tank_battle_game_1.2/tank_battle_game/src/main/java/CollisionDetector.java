/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * as well as bullets and map boundaries.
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
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after collision
                removeBulletAt(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after collision
                    removeBulletAt(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                removeBulletAt(game, i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Uses simple bounding box collision detection.
     * 
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assume both entities have a size of 20x20 for collision detection
        int size = 20;
        
        return (x1 < x2 + size && x1 + size > x2 && 
                y1 < y2 + size && y1 + size > y2);
    }
    
    /**
     * Removes a bullet at the specified index from the game.
     * 
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBulletAt(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        // Replace reference
        game.setBullets(newBullets);
    }
}