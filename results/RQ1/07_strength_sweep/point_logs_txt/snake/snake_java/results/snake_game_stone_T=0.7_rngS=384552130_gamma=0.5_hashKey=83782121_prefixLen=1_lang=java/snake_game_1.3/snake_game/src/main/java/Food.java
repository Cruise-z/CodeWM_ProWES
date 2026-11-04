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
     * @param map the game map to generate food on
     */
    public void generate(Map map) {
        // Generate a random position
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            // Generate random coordinates within map bounds
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            newPosition = new java.awt.Point(x, y);
            
            // Check if position is not occupied by snake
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
     * @return Point representing the food position
     */
    public java.awt.Point getPosition() {
        return position;
    }
    
    /**
     * Handles food consumption when snake eats the food.
     * In this implementation, this method doesn't need to do anything
     * as the food position is simply replaced when new food is generated.
     */
    public void consume() {
        // No action needed for consumption in this simple implementation
        // The food position is replaced when new food is generated
    }
}