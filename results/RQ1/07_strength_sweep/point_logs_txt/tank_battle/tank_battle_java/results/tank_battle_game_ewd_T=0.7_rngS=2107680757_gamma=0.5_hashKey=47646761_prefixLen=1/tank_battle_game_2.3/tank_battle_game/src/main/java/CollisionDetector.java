/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for detecting when tanks and bullets interact.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank (player or enemies).
     * When a collision is detected, the hit tank's health is reduced and the bullet is removed.
     * 
     * @param game The game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Create a list to store bullets that need to be removed after collision check
        java.util.List<Bullet> bulletsToRemove = new java.util.ArrayList<>();
        
        // Check each bullet against each tank (player and enemies)
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                bulletsToRemove.add(bullet);
                continue;
            }
            
            // Check collision with each enemy tank
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    bulletsToRemove.add(bullet);
                    break; // Break since bullet is destroyed after hitting one tank
                }
            }
        }
        
        // Remove bullets that caused collisions
        removeBullets(game, bulletsToRemove);
    }
    
    /**
     * Checks if a tank and a bullet are colliding.
     * A collision occurs when the bullet's position matches the tank's position.
     * 
     * @param tank The tank to check
     * @param bullet The bullet to check
     * @return true if collision detected, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple collision detection: exact position match
        return tank.getX() == bullet.getX() && tank.getY() == bullet.getY();
    }
    
    /**
     * Removes specified bullets from the game.
     * 
     * @param game The game instance
     * @param bulletsToRemove List of bullets to remove
     */
    private void removeBullets(Game game, java.util.List<Bullet> bulletsToRemove) {
        Bullet[] currentBullets = game.getBullets();
        Bullet[] newBullets = new Bullet[currentBullets.length - bulletsToRemove.size()];
        int newIndex = 0;
        
        for (Bullet bullet : currentBullets) {
            if (!bulletsToRemove.contains(bullet)) {
                newBullets[newIndex++] = bullet;
            }
        }
        
        // Update the game's bullet array
        game.setBullets(newBullets);
    }
}