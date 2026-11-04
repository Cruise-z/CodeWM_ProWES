/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets and tanks, as well as bullets and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and removes bullets that have collided or gone out of bounds.
     *
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Create lists to store valid bullets and tanks after collision checks
        Bullet[] validBullets = new Bullet[0];
        Tank[] validEnemies = new Tank[0];
        
        // Check collisions for each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            boolean bulletDestroyed = false;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                bulletDestroyed = true;
            }
            
            // Check collision with enemy tanks
            for (int i = 0; i < enemies.length; i++) {
                Tank enemy = enemies[i];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    bulletDestroyed = true;
                    
                    // Remove dead enemies
                    if (enemy.getHealth() <= 0) {
                        // Mark enemy as dead by setting to null
                        enemies[i] = null;
                    }
                }
            }
            
            // If bullet is not destroyed, check if it's still within map boundaries
            if (!bulletDestroyed) {
                if (map.isWithinBoundaries(bullet.getX(), bullet.getY())) {
                    // Add to valid bullets if still in bounds
                    Bullet[] tempBullets = new Bullet[validBullets.length + 1];
                    System.arraycopy(validBullets, 0, tempBullets, 0, validBullets.length);
                    tempBullets[validBullets.length] = bullet;
                    validBullets = tempBullets;
                }
            }
        }
        
        // Update game bullets
        game.setBullets(validBullets);
    }
    
    /**
     * Checks if two game entities are colliding.
     * Assumes both entities are simple rectangular shapes for collision detection.
     *
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangle collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming a fixed size for entities (e.g., 20x20 pixels)
        int size1 = 20;
        int size2 = 20;
        
        // Check if rectangles overlap
        return (x1 < x2 + size2 && x1 + size1 > x2 && 
                y1 < y2 + size2 && y1 + size1 > y2);
    }
}