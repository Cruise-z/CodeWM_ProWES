/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     * Ensures the food doesn't appear on top of the snake.
     * 
     * @param map the game map where food should be generated
     */
    public void generate(Map map) {
        // Generate a random position until we find one that's not occupied by the snake
        java.util.Random random = new java.util.Random();
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        boolean validPosition = false;
        while (!validPosition) {
            int x = random.nextInt(maxX + 1);
            int y = random.nextInt(maxY + 1);
            position.setLocation(x, y);
            
            // Check if position is not occupied by snake
            validPosition = !map.isOccupied(position);
        }
    }
    
    /**
     * Consumes the food by moving it to a new random position.
     * This method is called when the snake eats the food.
     * 
     * @param map the game map where food should be regenerated
     */
    public void consume(Map map) {
        generate(map);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return the position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return position;
    }
}