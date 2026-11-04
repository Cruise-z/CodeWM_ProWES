/**
 * CollisionDetector class handles collision detection between game entities.
 * It checks for collisions between bullets, tanks, and map boundaries.
 */
public class CollisionDetector {
    
    /**
     * Detects collisions between game entities.
     * 
     * @param player the player tank
     * @param enemies array of enemy tanks
     * @param bullets array of bullets
     * @param map the game map
     */
    public void detectCollisions(Tank player, Tank[] enemies, Bullet[] bullets, Map map) {
        // Get map boundaries
        int[] boundaries = map.getBoundaries();
        int mapWidth = boundaries[0];
        int mapHeight = boundaries[1];
        
        // Check collisions for player tank
        checkTankMapCollision(player, mapWidth, mapHeight);
        
        // Check collisions for enemy tanks
        for (Tank enemy : enemies) {
            if (enemy != null) {
                checkTankMapCollision(enemy, mapWidth, mapHeight);
            }
        }
        
        // Check bullet collisions
        for (int i = 0; i < bullets.length; i++) {
            Bullet bullet = bullets[i];
            if (bullet != null) {
                // Check collision with map boundaries
                if (bullet.getX() < 0 || bullet.getX() > mapWidth || 
                    bullet.getY() < 0 || bullet.getY() > mapHeight) {
                    bullets[i] = null;
                    continue;
                }
                
                // Check collision with player tank
                if (player != null && !player.equals(null)) {
                    if (checkCollision(bullet, player)) {
                        player.setHealth(player.getHealth() - 1);
                        bullets[i] = null;
                    }
                }
                
                // Check collision with enemy tanks
                for (Tank enemy : enemies) {
                    if (enemy != null && checkCollision(bullet, enemy)) {
                        enemy.setHealth(enemy.getHealth() - 1);
                        bullets[i] = null;
                        break;
                    }
                }
            }
        }
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * 
     * @param tank the tank to check
     * @param mapWidth the width of the map
     * @param mapHeight the height of the map
     */
    private void checkTankMapCollision(Tank tank, int mapWidth, int mapHeight) {
        int tankX = tank.getX();
        int tankY = tank.getY();
        int tankWidth = 40; // Assuming tank width is 40
        int tankHeight = 40; // Assuming tank height is 40
        
        // Check if tank is out of map boundaries
        if (tankX < 0) {
            tank.setX(0);
        } else if (tankX + tankWidth > mapWidth) {
            tank.setX(mapWidth - tankWidth);
        }
        
        if (tankY < 0) {
            tank.setY(0);
        } else if (tankY + tankHeight > mapHeight) {
            tank.setY(mapHeight - tankHeight);
        }
    }
    
    /**
     * Checks if two game objects collide.
     * 
     * @param obj1 first game object
     * @param obj2 second game object
     * @return true if objects collide, false otherwise
     */
    private boolean checkCollision(GameEntity obj1, GameEntity obj2) {
        int obj1X = obj1.getX();
        int obj1Y = obj1.getY();
        int obj1Width = obj1.getWidth();
        int obj1Height = obj1.getHeight();
        
        int obj2X = obj2.getX();
        int obj2Y = obj2.getY();
        int obj2Width = obj2.getWidth();
        int obj2Height = obj2.getHeight();
        
        return obj1X < obj2X + obj2Width &&
               obj1X + obj1Width > obj2X &&
               obj1Y < obj2Y + obj2Height &&
               obj1Y + obj1Height > obj2Y;
    }
}