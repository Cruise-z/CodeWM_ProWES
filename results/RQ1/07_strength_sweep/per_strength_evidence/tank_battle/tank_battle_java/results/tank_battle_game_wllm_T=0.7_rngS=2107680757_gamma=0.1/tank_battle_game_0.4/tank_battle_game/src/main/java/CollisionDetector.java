/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets and tanks.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the score board when collisions occur.
     *
     * @param bullets Array of active bullets in the game
     * @param enemies Array of enemy tanks
     * @param player  The player tank
     * @param scoreBoard The score board to update when collisions occur
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                // Handle collision with player
                player.setHealth(player.getHealth() - 10);
                scoreBoard.updateScore(10); // Add score for hitting player
                // Remove the bullet after collision
                // Note: Actual removal would require modifying the bullets array
                // This is simplified for demonstration purposes
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(bullet, enemy)) {
                    // Handle collision with enemy
                    enemy.setHealth(enemy.getHealth() - 10);
                    scoreBoard.updateScore(20); // Add score for hitting enemy
                    // Remove the bullet after collision
                    // Note: Actual removal would require modifying the bullets array
                    // This is simplified for demonstration purposes
                }
            }
        }
    }
    
    /**
     * Checks if a bullet and a tank are colliding.
     * Simple point-in-rectangle collision detection.
     *
     * @param bullet The bullet to check
     * @param tank   The tank to check
     * @return true if collision occurs, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet position is within tank bounds
        // Assuming tank has a size of 30x30 pixels centered at its position
        int tankLeft = tank.getX() - 15;
        int tankRight = tank.getX() + 15;
        int tankTop = tank.getY() - 15;
        int tankBottom = tank.getY() + 15;
        
        return bullet.getX() >= tankLeft && 
               bullet.getX() <= tankRight && 
               bullet.getY() >= tankTop && 
               bullet.getY() <= tankBottom;
    }
}