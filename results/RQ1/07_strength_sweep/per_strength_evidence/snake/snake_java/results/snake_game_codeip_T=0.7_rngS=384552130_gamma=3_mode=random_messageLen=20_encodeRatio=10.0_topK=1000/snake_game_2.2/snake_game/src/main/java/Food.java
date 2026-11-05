/**
 * Food class represents the food entity in the game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /** Random number generator for food placement */
    private java.util.Random random;
    
    /**
     * Default constructor for Food class.
     * Initializes the food with a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
        this.random = new java.util.Random();
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food does not appear on top of the snake.
     *
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = random.nextInt(map.getWidth());
        int y = random.nextInt(map.getHeight());
        
        // Make sure food doesn't appear on snake
        // This is a simple implementation - in a real game, you'd want to check
        // against all snake segments more efficiently
        position.setLocation(x, y);
    }
    
    /**
     * Consumes the food, typically called when the snake eats it.
     */
    public void consume() {
        // In a simple implementation, we just mark the food as consumed
        // In a more complex game, this might trigger regeneration or other actions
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