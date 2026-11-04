/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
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
        java.awt.Point newPosition;
        
        do {
            int x = random.nextInt(map.getWidth());
            int y = random.nextInt(map.getHeight());
            newPosition = new java.awt.Point(x, y);
        } while (map.isPositionOccupied(newPosition));
        
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}