/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the core collision rules for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates game state accordingly.
     * 
     * @param game The current game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        Map map = game.getMap();
        
        // Check collisions between player and enemy tanks
        for (Tank enemy : enemies) {
            if (isColliding(player, enemy)) {
                // Handle player-enemy collision
                player.setHealth(player.getHealth() - 10);
                enemy.setHealth(enemy.getHealth() - 10);
            }
        }
        
        // Check collisions between bullets and tanks
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            
            // Check collision with player tank
            if (isColliding(bullet, player)) {
                player.setHealth(player.getHealth() - 5);
                // Remove bullet from game
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(bullet, enemy)) {
                    enemy.setHealth(enemy.getHealth() - 20);
                    // Remove bullet from game
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check collisions between bullets and map boundaries
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (!map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                // Remove bullet that went out of bounds
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two game entities are colliding.
     * 
     * @param entity1 First game entity
     * @param entity2 Second game entity
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Simple bounding box collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities are squares of size 20x20
        int entitySize = 20;
        
        return (x1 < x2 + entitySize &&
                x1 + entitySize > x2 &&
                y1 < y2 + entitySize &&
                y1 + entitySize > y2);
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game The current game instance
     * @param index The index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        
        // Create new array without the bullet at given index
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        for (int i = 0; i < bullets.length; i++) {
            if (i != index) {
                newBullets[newIndex++] = bullets[i];
            }
        }
        
        // Update game bullets array
        game.getBullets()[index] = null; // Clear reference
        game.getBullets()[index] = null; // Double clear for safety
        
        // Replace the bullets array
        // Note: This is a simplified approach - in a real implementation
        // we would need to properly manage references
    }
}