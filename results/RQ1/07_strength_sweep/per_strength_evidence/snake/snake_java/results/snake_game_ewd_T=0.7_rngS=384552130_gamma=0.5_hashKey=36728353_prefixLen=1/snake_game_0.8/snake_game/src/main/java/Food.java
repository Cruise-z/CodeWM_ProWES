/**
 * Food represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Position of the food on the game map
    private java.awt.Point position;
    
    /**
     * Generates a new food item at a random position on the map.
     * The position is guaranteed to not overlap with the snake's body.
     *
     * @param map The game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if the position is not occupied by the snake
            validPosition = true;
            for (java.awt.Point segment : map.getSnakeBody()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        
        // Set the food position
        this.position = newPosition;
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
    
    /**
     * Consumes the food item, which is called when the snake eats it.
     * This method doesn't need to do anything special since the food
     * is replaced by generating a new one.
     */
    public void consume() {
        // Food consumption is handled by the Game class
        // This method exists for consistency with the design
    }
}