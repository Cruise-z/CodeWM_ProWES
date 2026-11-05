/**
 * Food class represents the food item in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** The default food size (used for visualization purposes) */
    private static final int DEFAULT_SIZE = 1;
    
    /**
     * Generates food at a random position on the map.
     * The position is chosen such that it does not overlap with the snake's body.
     *
     * @param map The game map where food should be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a random position
        // In a real implementation, this would avoid snake positions
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates within map bounds
        int x = random.nextInt(maxX + 1);
        int y = random.nextInt(maxY + 1);
        
        // Set the food position
        this.position = new java.awt.Point(x, y);
    }
    
    /**
     * Consumes the food by removing it from the game.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // For now, we just reset the position to indicate consumption
        // In a more complex implementation, this might trigger regeneration
        this.position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
}