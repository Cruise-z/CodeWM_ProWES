/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and handles appropriate responses.
     * This method checks for collisions between bullets and tanks, as well as
     * bullets going out of bounds.
     *
     * @param game the game instance containing all entities to check for collisions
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
            if (bullet == null) continue;
            
            // Check collision with player tank
            if (player != null && isColliding(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (enemy != null && isColliding(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check if bullets go out of bounds
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet == null) continue;
            
            if (!isWithinBounds(bullet, map)) {
                // Remove bullet that went out of bounds
                removeBullet(game, i);
            }
        }
    }
    
    /**
     * Checks if two entities are colliding.
     * This is a simple bounding box collision detection.
     *
     * @param entity1 first entity to check
     * @param entity2 second entity to check
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(Entity entity1, Entity entity2) {
        // Simple rectangular collision detection
        int x1 = entity1.getX();
        int y1 = entity1.getY();
        int x2 = entity2.getX();
        int y2 = entity2.getY();
        
        // Assuming both entities have a size of 20x20 for collision detection
        int size = 20;
        
        return x1 < x2 + size && x1 + size > x2 && y1 < y2 + size && y1 + size > y2;
    }
    
    /**
     * Checks if a bullet is within the game boundaries.
     *
     * @param bullet the bullet to check
     * @param map the game map
     * @return true if the bullet is within bounds, false otherwise
     */
    private boolean isWithinBounds(Bullet bullet, Map map) {
        // Get map boundaries
        int minX = map.getBoundaries().x;
        int minY = map.getBoundaries().y;
        int maxX = minX + map.getBoundaries().width;
        int maxY = minY + map.getBoundaries().height;
        
        // Check if bullet position is within boundaries
        return bullet.getX() >= minX && bullet.getX() <= maxX &&
               bullet.getY() >= minY && bullet.getY() <= maxY;
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * This method updates the bullets array by removing the bullet at the given index.
     *
     * @param game the game instance
     * @param index the index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        if (index < 0 || index >= bullets.length) return;
        
        // Create a new array without the bullet at the specified index
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        int newIndex = 0;
        
        for (int i = 0; i < bullets.length; i++) {
            if (i != index) {
                newBullets[newIndex++] = bullets[i];
            }
        }
        
        // Update the game's bullets array
        game.setBullets(newBullets);
    }
}