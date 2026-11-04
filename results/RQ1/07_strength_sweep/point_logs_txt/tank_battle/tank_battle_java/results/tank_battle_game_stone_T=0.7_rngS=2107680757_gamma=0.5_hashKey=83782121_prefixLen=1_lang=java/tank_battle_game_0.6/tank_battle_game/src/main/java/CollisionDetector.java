/**
 * CollisionDetector class handles collision detection between game entities.
 * It implements the core rules for determining when collisions occur
 * and what actions should be taken.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks, as well as bullets and map boundaries.
     * This method processes all active bullets and checks for collisions with tanks and map boundaries.
     * When collisions are detected, appropriate actions are taken (e.g., reducing tank health,
     * removing bullets).
     *
     * @param game the Game instance containing all game entities
     */
    public void detectCollisions(Game game) {
        // Get references to game entities
        Bullet[] bullets = game.getBullets();
        Tank[] enemies = game.getEnemies();
        Tank player = game.getPlayer();
        Map map = game.getMap();
        
        // Create lists to store valid bullets and alive tanks after collision processing
        java.util.List<Bullet> validBullets = new java.util.ArrayList<>();
        java.util.List<Tank> aliveEnemies = new java.util.ArrayList<>();
        
        // Process each bullet
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            boolean bulletDestroyed = false;
            
            // Check collision with player tank
            if (player != null && !bulletDestroyed) {
                if (isColliding(bullet, player)) {
                    // Reduce player health
                    player.setHealth(player.getHealth() - 10);
                    bulletDestroyed = true;
                }
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy != null && !bulletDestroyed) {
                    if (isColliding(bullet, enemy)) {
                        // Reduce enemy health
                        enemy.setHealth(enemy.getHealth() - 10);
                        bulletDestroyed = true;
                        
                        // If enemy health is depleted, remove it
                        if (enemy.getHealth() <= 0) {
                            // Mark enemy as dead (we'll filter it out later)
                        } else {
                            aliveEnemies.add(enemy);
                        }
                    }
                }
            }
            
            // Check collision with map boundaries
            if (!bulletDestroyed && !map.getBoundaries().contains(bullet.getX(), bullet.getY())) {
                bulletDestroyed = true;
            }
            
            // If bullet wasn't destroyed, keep it
            if (!bulletDestroyed) {
                validBullets.add(bullet);
            }
        }
        
        // Update bullets in game
        game.setBullets(validBullets.toArray(new Bullet[0]));
        
        // Update enemies in game (remove dead ones)
        game.setEnemies(aliveEnemies.toArray(new Tank[0]));
    }
    
    /**
     * Checks if two game entities (bullet and tank) are colliding.
     * Collision is determined by comparing their positions.
     *
     * @param bullet the bullet entity
     * @param tank the tank entity
     * @return true if the bullet and tank are colliding, false otherwise
     */
    private boolean isColliding(Bullet bullet, Tank tank) {
        // Simple collision detection: check if bullet and tank occupy the same position
        return bullet.getX() == tank.getX() && bullet.getY() == tank.getY();
    }
}