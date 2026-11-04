/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detect collisions between bullets, tanks, and map boundaries.
     * This method checks for collisions and updates the game state accordingly.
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
                
                // Remove bullet from array
                removeBullet(bullets, i);
                i--; // Adjust index after removal
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                if (isColliding(bullet, enemies[j])) {
                    // Handle enemy hit
                    enemies[j].setHealth(enemies[j].getHealth() - 10);
                    
                    // Remove bullet from array
                    removeBullet(bullets, i);
                    i--; // Adjust index after removal
                    break;
                }
            }
            
            // Check if bullet is out of bounds
            if (!map.isInBounds(bullet.getX(), bullet.getY())) {
                // Remove bullet from array
                removeBullet(bullets, i);
                i--; // Adjust index after removal
            }
        }
    }
    
    /**
     * Check if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a fixed size (e.g., 30x30 pixels)
        int tankSize = 30;
        return (bullet.getX() >= tank.getX() && 
                bullet.getX() <= tank.getX() + tankSize &&
                bullet.getY() >= tank.getY() && 
                bullet.getY() <= tank.getY() + tankSize);
    }
    
    /**
     * Remove a bullet from the array by shifting elements.
     * This method modifies the bullet array in place.
     *
     * @param bullets array of bullets
     * @param index index of the bullet to remove
     */
    private void removeBullet(Bullet[] bullets, int index) {
        // Shift elements to the left to overwrite the removed bullet
        for (int i = index; i < bullets.length - 1; i++) {
            bullets[i] = bullets[i + 1];
        }
        // Set last element to null
        bullets[bullets.length - 1] = null;
    }
}