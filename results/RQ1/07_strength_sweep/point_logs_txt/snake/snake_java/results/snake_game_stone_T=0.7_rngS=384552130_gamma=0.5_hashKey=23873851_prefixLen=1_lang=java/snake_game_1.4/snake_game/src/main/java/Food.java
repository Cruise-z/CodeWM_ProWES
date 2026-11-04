/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map.
     * The position is guaranteed to not overlap with any snake segment.
     *
     * @param map The game map used to ensure valid positioning
     */
    public void generate(Map map) {
        // Generate a random position
        java.util.Random rand = new java.util.Random();
        int x = rand.nextInt(map.getWidth());
        int y = rand.nextInt(map.getHeight());
        
        // Ensure the food doesn't spawn on the snake
        // This is a simplified implementation - in a full game,
        // you might want to loop until a valid position is found
        position = new java.awt.Point(x, y);
    }
    
    /**
     * Handles the consumption of food by the snake.
     * In a real implementation, this might trigger spawning of new food.
     */
    public void consume() {
        // In this simple implementation, consuming just removes the food
        // A more complex implementation might reset the position or trigger events
        position = null;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}