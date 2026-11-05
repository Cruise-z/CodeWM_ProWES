/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * This method checks if any bullet has collided with any tank (player or enemies).
     * When a collision is detected, the affected tank's health is reduced and the bullet is removed.
     * 
     * @param game the game instance containing all entities
     */
    public void detectCollisions(Game game) {
        // Get all game entities
        Tank player = game.getPlayer();
        Tank[] enemies = game.getEnemies();
        Bullet[] bullets = game.getBullets();
        
        // Create a list to store bullets that should be removed after collision check
        java.util.List<Bullet> bulletsToRemove = new java.util.ArrayList<>();
        
        // Check collisions between bullets and player tank
        if (player.isAlive()) {
            for (Bullet bullet : bullets) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    
                    // Mark bullet for removal
                    bulletsToRemove.add(bullet);
                }
            }
        }
        
        // Check collisions between bullets and enemy tanks
        for (Tank enemy : enemies) {
            if (enemy.isAlive()) {
                for (Bullet bullet : bullets) {
                    if (isColliding(bullet, enemy)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        
                        // Mark bullet for removal
                        bulletsToRemove.add(bullet);
                    }
                }
            }
        }
        
        // Remove collided bullets from the game
        removeBullets(game, bulletsToRemove);
    }
    
    /**
     * Checks if two game entities are colliding.
     * This method uses simple rectangle intersection for collision detection.
     * 
     * @param entity1 the first entity (bullet or tank)
     * @param entity2 the second entity (bullet or tank)
     * @return true if entities are colliding, false otherwise
     */
    private boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Get bounding rectangles for both entities
        java.awt.Rectangle rect1 = entity1.getBoundingRectangle();
        java.awt.Rectangle rect2 = entity2.getBoundingRectangle();
        
        // Check if rectangles intersect
        return rect1.intersects(rect2);
    }
    
    /**
     * Removes specified bullets from the game.
     * 
     * @param game the game instance
     * @param bulletsToRemove the list of bullets to remove
     */
    private void removeBullets(Game game, java.util.List<Bullet> bulletsToRemove) {
        // Get current bullets
        Bullet[] currentBullets = game.getBullets();
        
        // Create new array without the bullets to remove
        Bullet[] newBullets = new Bullet[currentBullets.length - bulletsToRemove.size()];
        int index = 0;
        
        for (Bullet bullet : currentBullets) {
            if (!bulletsToRemove.contains(bullet)) {
                newBullets[index++] = bullet;
            }
        }
        
        // Update game bullets
        game.setBullets(newBullets);
    }
}