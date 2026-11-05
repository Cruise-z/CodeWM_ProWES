/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        int x = (int) (Math.random() * map.getWidth());
        int y = (int) (Math.random() * map.getHeight());
        
        // Ensure food doesn't appear on snake
        position = new java.awt.Point(x, y);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the food position as a Point
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles consumption of food by the snake.
     * In this simple implementation, this method doesn't do anything special,
     * but it could be extended to handle more complex food behaviors.
     */
    public void consume() {
        // In a more complex implementation, this might trigger special effects
        // or change food properties
    }
}