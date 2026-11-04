/**
 * CollisionDetector class handles collision detection between game entities.
 * This class implements the pure rule logic for detecting collisions
 * between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between bullets and tanks.
     * Updates the score board when collisions occur.
     *
     * @param bullets array of bullets to check for collisions
     * @param enemies array of enemy tanks to check for collisions
     * @param player the player tank to check for collisions
     * @param scoreBoard the score board to update when collisions occur
     */
    public void detectCollisions(Bullet[] bullets, Tank[] enemies, Tank player, ScoreBoard scoreBoard) {
        // Check collisions between bullets and enemy tanks
        for (Bullet bullet : bullets) {
            if (bullet == null) {
                continue;
            }
            
            // Check collision with player tank
            if (checkCollision(bullet, player)) {
                // Handle player hit
                player.setHealth(player.getHealth() - 10);
                scoreBoard.updateScore(10); // Add points for hitting player
                continue; // Remove bullet after collision
            }
            
            // Check collision with enemy tanks
            for (Tank enemy : enemies) {
                if (enemy == null) {
                    continue;
                }
                
                if (checkCollision(bullet, enemy)) {
                    // Handle enemy hit
                    enemy.setHealth(enemy.getHealth() - 10);
                    scoreBoard.updateScore(50); // Add points for hitting enemy
                    break; // Remove bullet after collision
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with the map boundaries.
     *
     * @param tank the tank to check for boundary collision
     * @param map the map to check against
     */
    public void checkTankBoundaryCollision(Tank tank, Map map) {
        // Get tank boundaries
        int tankLeft = tank.getX();
        int tankRight = tank.getX() + tank.getWidth();
        int tankTop = tank.getY();
        int tankBottom = tank.getY() + tank.getHeight();
        
        // Get map boundaries
        int[] mapBoundaries = map.getBoundaries();
        int mapWidth = mapBoundaries[0];
        int mapHeight = mapBoundaries[1];
        
        // Check if tank is outside map boundaries
        if (tankLeft < 0 || tankRight > mapWidth || tankTop < 0 || tankBottom > mapHeight) {
            // Handle boundary collision (e.g., stop tank movement or reduce health)
            tank.setHealth(tank.getHealth() - 5); // Reduce health on boundary collision
        }
    }
    
    /**
     * Checks if two game entities collide.
     * This is a simple axis-aligned bounding box (AABB) collision detection.
     *
     * @param entity1 the first entity to check
     * @param entity2 the second entity to check
     * @return true if the entities collide, false otherwise
     */
    private boolean checkCollision(GameEntity entity1, GameEntity entity2) {
        // Get positions and dimensions of both entities
        int left1 = entity1.getX();
        int right1 = entity1.getX() + entity1.getWidth();
        int top1 = entity1.getY();
        int bottom1 = entity1.getY() + entity1.getHeight();
        
        int left2 = entity2.getX();
        int right2 = entity2.getX() + entity2.getWidth();
        int top2 = entity2.getY();
        int bottom2 = entity2.getY() + entity2.getHeight();
        
        // Check if rectangles overlap
        return left1 < right2 && right1 > left2 && top1 < bottom2 && bottom1 > top2;
    }
}