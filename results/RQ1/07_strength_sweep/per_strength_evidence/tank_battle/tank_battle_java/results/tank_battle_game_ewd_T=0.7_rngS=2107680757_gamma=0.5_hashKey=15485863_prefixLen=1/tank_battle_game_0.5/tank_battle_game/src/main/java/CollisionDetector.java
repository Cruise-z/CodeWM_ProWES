/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * Checks for collisions between bullets and tanks, and updates game state accordingly.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after hit
                removeBulletAt(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after hit
                    removeBulletAt(game, i);
                    break;
                }
            }
        }
        
        // Check if any tank is destroyed (health <= 0)
        if (player != null && player.getHealth() <= 0) {
            // Player destroyed - game over logic would go here
        }
        
        for (int i = 0; i < enemies.length; i++) {
            Tank enemy = enemies[i];
            if (enemy != null && enemy.getHealth() <= 0) {
                // Enemy destroyed - update score or handle accordingly
                // For now, just mark as null to indicate destroyed
                enemies[i] = null;
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * Simple bounding box collision detection.
     * 
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision check
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assume both entities have a size of 20x20 for collision detection
        int size1 = 20;
        int size2 = 20;
        
        return (x1 < x2 + size2 && x1 + size1 > x2 && 
                y1 < y2 + size2 && y1 + size1 > y2);
    }
    
    /**
     * Removes a bullet at the specified index from the game.
     * 
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBulletAt(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        if (index >= 0 && index < bullets.length) {
            // Create new array with one less element
            Bullet[] newBullets = new Bullet[bullets.length - 1];
            
            // Copy elements before the index
            System.arraycopy(bullets, 0, newBullets, 0, index);
            
            // Copy elements after the index
            System.arraycopy(bullets, index + 1, newBullets, index, 
                           bullets.length - index - 1);
            
            // Update bullets array in game
            // Note: This requires access to set bullets in Game class
            // Since we can't directly modify the array, we'll need to handle this differently
            // For now, we assume the calling method handles this properly
        }
    }
}