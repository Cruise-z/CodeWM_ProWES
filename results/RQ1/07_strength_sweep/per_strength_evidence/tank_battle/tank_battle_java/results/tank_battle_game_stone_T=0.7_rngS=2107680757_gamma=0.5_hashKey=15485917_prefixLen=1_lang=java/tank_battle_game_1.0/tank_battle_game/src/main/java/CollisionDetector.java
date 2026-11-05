/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * This method checks for collisions between bullets and tanks,
     * and updates the game state accordingly.
     * 
     * @param game the Game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Check collisions between bullets and player tank
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (isColliding(player, bullet)) {
                // Reduce player health when hit
                player.setHealth(player.getHealth() - 10);
                
                // Remove the bullet that hit the player
                removeBullet(game, i);
                break; // Only process one collision per frame to avoid issues
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            for (Tank enemy : enemies) {
                if (isColliding(enemy, bullet)) {
                    // Reduce enemy health when hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove the bullet that hit the enemy
                    removeBullet(game, i);
                    break; // Only process one collision per bullet per frame
                }
            }
        }
        
        // Check collisions between player tank and enemy tanks
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Reduce player health when colliding with enemy
                player.setHealth(player.getHealth() - 5);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 the first entity
     * @param entity2 the second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Bullet entity2) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30 and bullet size is 5x5
        int tankSize = 30;
        int bulletSize = 5;
        
        // Calculate center points
        int tankCenterX = entity1.getX() + tankSize / 2;
        int tankCenterY = entity1.getY() + tankSize / 2;
        int bulletCenterX = entity2.getX() + bulletSize / 2;
        int bulletCenterY = entity2.getY() + bulletSize / 2;
        
        // Calculate distance between centers
        int dx = tankCenterX - bulletCenterX;
        int dy = tankCenterY - bulletCenterY;
        double distance = Math.sqrt(dx * dx + dy * dy);
        
        // Collision occurs if distance is less than sum of half sizes
        return distance < (tankSize / 2 + bulletSize / 2);
    }
    
    /**
     * Checks if two tank entities are colliding.
     * This is a simple bounding box collision detection.
     * 
     * @param entity1 the first tank
     * @param entity2 the second tank
     * @return true if tanks are colliding, false otherwise
     */
    private boolean isColliding(Tank entity1, Tank entity2) {
        // Simple bounding box collision detection
        // Assuming tank size is 30x30
        int tankSize = 30;
        
        // Calculate bounding boxes
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Check if rectangles overlap
        return (x1 < x2 + tankSize && x1 + tankSize > x2 && 
                y1 < y2 + tankSize && y1 + tankSize > y2);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game the Game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        // Get current bullets
        Bullet[] bullets = game.getBullets();
        
        // Create new array without the bullet at index
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        // Copy all bullets except the one at index
        for (int i = 0; i < bullets.length; i++) {
            if (i != index) {
                newBullets[newIndex++] = bullets[i];
            }
        }
        
        // Update game bullets
        game.setBullets(newBullets);
    }
}