/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, and updates
     * the game state accordingly.
     *
     * @param game the current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between bullets and tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, bullet);
                continue;
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, bullet);
                    break;
                }
            }
        }
        
        // Check if any tank has been destroyed (health <= 0)
        // Player destruction handling would go here
        // Enemy destruction handling would go here
        
        // Check if bullets are out of bounds
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                removeBullet(game, bullet);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple rectangular collision detection
        // Assuming both entities have getX(), getY(), getWidth(), getHeight() methods
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
    
    /**
     * Removes a bullet from the game.
     * This method removes the specified bullet from the game's bullet array.
     *
     * @param game the current game instance
     * @param bullet the bullet to remove
     */
    private void removeBullet(Game game, Bullet bullet) {
        // Get current bullets
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array without the specified bullet
        Bullet[] newBullets = new Bullet[currentBullets.length - 1];
        int index = 0;
        
        for (Bullet b : currentBullets) {
            if (b != bullet) {
                newBullets[index++] = b;
            }
        }
        
        // Update game bullets
        game.setBullets(newBullets);
    }
}