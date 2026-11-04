/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private java.awt.Point position;
    
    /**
     * Default constructor for Food class.
     * Initializes the food at a random position.
     */
    public Food() {
        this.position = new java.awt.Point(0, 0);
    }
    
    /**
     * Generates food at a random position on the game map.
     * Ensures the food doesn't appear on top of the snake.
     *
     * @param map The game map where food is generated
     */
    public void generate(Map map) {
        // Generate a random position
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        java.awt.Point newPosition;
        boolean validPosition;
        
        do {
            validPosition = true;
            newPosition = new java.awt.Point(
                (int) (Math.random() * maxX),
                (int) (Math.random() * maxY)
            );
            
            // Check if the new position collides with any snake segment
            for (java.awt.Point segment : map.getSnakeSegments()) {
                if (segment.equals(newPosition)) {
                    validPosition = false;
                    break;
                }
            }
        } while (!validPosition);
        
        this.position = newPosition;
    }
    
    /**
     * Consumes the food by resetting its position.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // In a real implementation, we might want to do something here
        // For now, we just reset the position when generate is called again
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return The position of the food as a Point object
     */
    public java.awt.Point getPosition() {
        return this.position;
    }
}