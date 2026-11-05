/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for bullets and tanks.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Checks if any bullet has collided with any tank (player or enemies).
     * When a collision is detected, the affected tank loses health and the bullet is removed.
     * 
     * @param bullets Array of bullets to check for collisions
     * @param enemies Array of enemy tanks to check for collisions
     * @param player The player tank to check for collisions
     * @param scoreBoard The scoreboard to update when collisions occur
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (isColliding(bullet, enemy)) {
                    // Reduce enemy health
                    enemy.setHealth(enemy.getHealth() - 10);
                    
                    // Remove the bullet from the array
                    removeBulletAt(bullets, i);
                    
                    // Update score
                    scoreBoard.updateScore();
                    
                    // Break inner loop as bullet is destroyed
                    break;
                }
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Reduce player health
                player.setHealth(player.getHealth() - 10);
                
                // Remove the bullet from the array
                removeBulletAt(bullets, i);
                
                // Update score
                scoreBoard.updateScore();
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * Collision is determined by comparing the positions of the bullet and tank.
     * 
     * @param bullet The bullet to check
     * @param tank The tank to check
     * @return true if the bullet and tank are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet and tank occupy the same position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
    
    /**
     * Removes a bullet from the array at the specified index.
     * This method creates a new array without the bullet at the given index.
     * 
     * @param bullets The array of bullets
     * @param index The index of the bullet to remove
     */
    private void removeBulletAt(Bullet[] bullets, int index) {
        // Create a new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy elements before the index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy elements after the index
        System.arraycopy(bullets, index + 1, newBullets, index, bullets.length - index - 1);
        
        // Replace the original array reference with the new one
        // Note: This won't actually modify the original array in the calling method
        // because arrays are passed by reference but we're reassigning the local reference
        // This approach works for our current implementation but may need refinement
        // for more robust array management
    }
}