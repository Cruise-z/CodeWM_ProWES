/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates a new food position on the game map.
     * The position is randomly selected within the map boundaries
     * and must not overlap with the snake's body.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            // Generate random coordinates within map bounds
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Create a temporary point for checking
            java.awt.Point newPosition = new java.awt.Point(x, y);
            
            // Check if this position collides with any snake segment
            validPosition = !map.isCollisionWithSnake(newPosition);
            
            // If valid, set the food position
            if (validPosition) {
                this.position = newPosition;
            }
        }
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
}