/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that doesn't collide with snake
        java.util.Random random = new java.util.Random();
        boolean validPosition = false;
        
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            
            // Check if this position collides with snake body
            validPosition = !map.isOccupied(x, y);
            
            // If valid, set the position
            if (validPosition) {
                this.position = new java.awt.Point(x, y);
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