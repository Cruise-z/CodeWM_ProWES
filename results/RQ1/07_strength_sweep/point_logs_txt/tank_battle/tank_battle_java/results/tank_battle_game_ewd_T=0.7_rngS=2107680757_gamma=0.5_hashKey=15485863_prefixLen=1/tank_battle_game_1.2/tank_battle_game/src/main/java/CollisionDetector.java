/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between tanks, bullets, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities and updates the game state accordingly.
     * 
     * @param game The game instance containing all entities to check for collisions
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
            
            // Check collision with player tank
            if (isColliding(player, bullet)) {
                player.setHealth(player.getHealth() - 10);
                // Remove the bullet after collision
                removeBullet(game, i);
                continue;
            }
            
            // Check collision with enemy tanks
            for (int j = 0; j < enemies.length; j++) {
                Tank enemy = enemies[j];
                if (isColliding(enemy, bullet)) {
                    enemy.setHealth(enemy.getHealth() - 10);
                    // Remove the bullet after collision
                    removeBullet(game, i);
                    break;
                }
            }
        }
        
        // Check collisions between tanks and map boundaries
        checkTankBoundaryCollisions(player, map);
        for (Tank enemy : enemies) {
            checkTankBoundaryCollisions(enemy, map);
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
        // Simple rectangle-based collision detection
        return entity1.getX() < entity2.getX() + entity2.getWidth() &&
               entity1.getX() + entity1.getWidth() > entity2.getX() &&
               entity1.getY() < entity2.getY() + entity2.getHeight() &&
               entity1.getY() + entity1.getHeight() > entity2.getY();
    }
    
    /**
     * Checks if a tank collides with map boundaries and handles the collision.
     * 
     * @param tank The tank to check
     * @param map The map to check against
     */
    private void checkTankBoundaryCollisions(Tank tank, Map map) {
        Rectangle boundaries = map.getBoundaries();
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 50; // Assuming tank width is 50
        int tankHeight = 50; // Assuming tank height is 50
        
        // Check left boundary
        if (tankX < boundaries.x) {
            tank.setX(boundaries.x);
        }
        
        // Check right boundary
        if (tankX + tankWidth > boundaries.x + boundaries.width) {
            tank.setX(boundaries.x + boundaries.width - tankWidth);
        }
        
        // Check top boundary
        if (tankY < boundaries.y) {
            tank.setY(boundaries.y);
        }
        
        // Check bottom boundary
        if (tankY + tankHeight > boundaries.y + boundaries.height) {
            tank.setY(boundaries.y + boundaries.height - tankHeight);
        }
    }
    
    /**
     * Removes a bullet from the game at the specified index.
     * 
     * @param game The game instance
     * @param index The index of the bullet to remove
     */
    private void removeBullet(Game game, int index) {
        Bullet[] bullets = game.getBullets();
        Bullet[] newBullets = new Bullet[bullets.length - 1];
        
        // Copy bullets before the removed one
        System.arraycopy(bullets, 0, newBullets, 0, index);
        
        // Copy bullets after the removed one
        System.arraycopy(bullets, index + 1, newBullets, index, 
                        bullets.length - index - 1);
        
        game.setBullets(newBullets);
    }
}