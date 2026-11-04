/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions and handles appropriate responses.
     *
     * @param bullets array of bullets in the game
     * @param enemies array of enemy tanks
     * @param player the player tank
     * @param map the game map
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, Map map) {
        // Check bullet collisions with enemies and player
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                
                // Remove bullet after collision
                removeBullet(bullets, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                if (isColliding(bullet, enemies[j])) {
                    // Handle enemy hit
                    enemies[j].setHealth(enemies[j].getHealth() - 10);
                    
                    // Remove bullet after collision
                    removeBullet(bullets, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet if it goes out of bounds
                removeBullet(bullets, i);
                i--; // Adjust index after removal
            }
        }
        
        // Check if player is out of bounds
        if (!map.isInBounds(player.getX(), player.getY())) {
            player.setHealth(0); // Player dies if out of bounds
        }
        
        // Check if any enemy is out of bounds
        for (Tank enemy : enemies) {
            if (!map.isInBounds(enemy.getX(), enemy.getY())) {
                enemy.setHealth(0); // Enemy dies if out of bounds
            }
        }
    }
    
    /**
     * Helper method to check if two entities are colliding.
     * This simple implementation uses bounding box collision detection.
     *
     * @param entity1 first entity
     * @param entity2 second entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet entity1, Tank entity2) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels for collision detection
        int tankSize = 30;
        int bulletSize = 5;
        
        return (entity1.getX() > entity2.getX() && 
                entity1.getX() < entity2.getX() + tankSize &&
                entity1.getY() > entity2.getY() && 
                entity1.getY() < entity2.getY() + tankSize);
    }
    
    /**
     * Helper method to remove a bullet from the array.
     * This method shifts elements to fill the gap left by removing a bullet.
     *
     * @param bullets array of bullets
     * @param index index of bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Shift all elements after the removed bullet one position to the left
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null
        bullets[bullets.length - 1] = null;
    }
}