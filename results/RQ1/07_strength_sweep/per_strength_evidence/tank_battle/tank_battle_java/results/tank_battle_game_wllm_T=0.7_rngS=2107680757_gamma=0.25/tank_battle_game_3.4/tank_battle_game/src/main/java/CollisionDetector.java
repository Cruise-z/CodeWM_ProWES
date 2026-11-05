/**
 * CollisionDetector class is responsible for detecting collisions between game entities.
 * This class implements the core collision detection logic for the tank game.
 */
public class CollisionDetector {
    
    /**
     * Checks if two game entities are colliding.
     * This method determines if two rectangular objects overlap.
     *
     * @param entity1 First game entity (e.g., bullet, tank)
     * @param entity2 Second game entity (e.g., bullet, tank)
     * @return true if the entities are colliding, false otherwise
     */
    public boolean isColliding(GameEntity entity1, GameEntity entity2) {
        // Get bounding rectangles for both entities
        java.awt.Rectangle rect1 = entity1.getBoundingRectangle();
        java.awt.Rectangle rect2 = entity2.getBoundingRectangle();
        
        // Check if rectangles intersect
        return rect1.intersects(rect2);
    }
    
    /**
     * Checks if a tank collides with map boundaries.
     * This method ensures tanks don't move outside the playable area.
     *
     * @param tank The tank to check boundary collision for
     * @param boundaries The map boundaries rectangle
     */
    public void checkBoundaryCollision(Tank tank, java.awt.Rectangle boundaries) {
        // Get tank's bounding rectangle
        java.awt.Rectangle tankRect = tank.getBoundingRectangle();
        
        // Check if tank is outside the boundaries
        if (!boundaries.contains(tankRect)) {
            // Adjust tank position to stay within boundaries
            adjustTankPosition(tank, boundaries);
        }
    }
    
    /**
     * Adjusts tank position to ensure it stays within map boundaries.
     * This method modifies the tank's position if it goes outside the playable area.
     *
     * @param tank The tank whose position needs adjustment
     * @param boundaries The map boundaries rectangle
     */
    private void adjustTankPosition(Tank tank, java.awt.Rectangle boundaries) {
        // Get tank's bounding rectangle
        java.awt.Rectangle tankRect = tank.getBoundingRectangle();
        
        // Calculate adjustments needed
        int newX = tank.getX();
        int newY = tank.getY();
        
        // Adjust x position if tank is outside left or right boundaries
        if (tankRect.x < boundaries.x) {
            newX = boundaries.x;
        } else if (tankRect.x + tankRect.width > boundaries.x + boundaries.width) {
            newX = boundaries.x + boundaries.width - tankRect.width;
        }
        
        // Adjust y position if tank is outside top or bottom boundaries
        if (tankRect.y < boundaries.y) {
            newY = boundaries.y;
        } else if (tankRect.y + tankRect.height > boundaries.y + boundaries.height) {
            newY = boundaries.y + boundaries.height - tankRect.height;
        }
        
        // Update tank position
        tank.setPosition(newX, newY);
    }
}