/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method updates the game state based on detected collisions.
     * 
     * @param game The game instance containing all entities to check for collisions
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
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet from game (mark for removal)
                bullets[i] = null;
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                if (enemies[j] != null && isColliding(enemies[j], bullet)) {
                    enemies[j].setHealth(enemies[j].getHealth() - 10);
                    // Remove bullet from game (mark for removal)
                    bullets[i] = null;
                    break;
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            if (bullets[i] != null) {
                Bullet bullet = bullets[i];
                java.awt.Rectangle boundaries = map.getBoundaries();
                
                // If bullet goes out of bounds, remove it
                if (!boundaries.contains(bullet.getX(), bullet.getY())) {
                    bullets[i] = null;
                }
            }
        }
        
        // Clean up removed bullets from the array
        cleanUpBullets(game);
    }
    
    /**
     * Check if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple circle-based collision detection
        // For simplicity, assume tank is a point at its center
        // And bullet is a point at its center
        int distanceX = Math.abs(entity1.getX() - entity2.getX());
        int distanceY = Math.abs(entity1.getY() - entity2.getY());
        // Using Pythagorean theorem to calculate distance
        double distance = Math.sqrt(distanceX * distanceX + distanceY * distanceY);
        
        // Assume tank radius is 20 and bullet radius is 5
        // If distance is less than sum of radii, they collide
        return distance < 25;
    }
    
    /**
     * Clean up the bullets array by removing null entries.
     * 
     * @param game The game instance containing the bullets array to clean
     */
    private void cleanUpBullets(Game game) {
        Bullet[] oldBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[oldBullets.length];
        int newIndex = 0;
        
        // Copy non-null bullets to new array
        for (int i = 0; i < oldBullets.length; i++) {
            if (oldBullets[i] != null) {
                newBullets[newIndex++] = oldBullets[i];
            }
        }
        
        // If we have fewer bullets, resize the array
        if (newIndex < oldBullets.length) {
            Bullet[] resizedBullets = new Bullet[newIndex];
            System.arraycopy(newBullets, 0, resizedBullets, 0, newIndex);
            game.setBullets(resizedBullets);
        } else {
            game.setBullets(newBullets);
        }
    }
}