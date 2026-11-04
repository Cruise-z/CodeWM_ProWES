/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, updating game state accordingly.
     * 
     * @param game The current game instance containing all entities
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
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove bullet after collision
                removeBulletAt(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy == null || enemy.getHealth() <= 0) {
                    continue;
                }
                
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove bullet after collision
                    removeBulletAt(game, i);
                    break;
                }
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param tank The tank entity
     * @param bullet The bullet entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Tank tank, Bullet bullet) {
        // Simple point-in-rectangle collision detection
        // Assuming tank is represented as a point (center) for simplicity
        int tankX = tank.getX();
        int tankY = tank.getY();
        int bulletX = bullet.getX();
        int bulletY = bullet.getY();
        
        // Define a simple collision radius
        final int COLLISION_RADIUS = 15;
        
        // Calculate distance between tank and bullet
        int dx = tankX - bulletX;
        int dy = tankY - bulletY;
        int distanceSquared = dx * dx + dy * dy;
        
        // Check if distance is less than collision radius
        return distanceSquared <= COLLISION_RADIUS * COLLISION_RADIUS;
    }
    
    /**
     * Removes a bullet at the specified index from the game's bullet array.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBulletAt(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        if (index < 0 || index >= bullets.length) {
            return;
        }
        
        // Create new array with one less element
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        // Copy elements before the removed index
        System.arraycopy(bullets, 0, newBullets, 0, index);
        // Copy elements after the removed index
        System.arraycopy(bullets, index + 1, newBullets, index, bullets.length - index - 1);
        // Replace reference
        game.setBullets(newBullets);
    }
}