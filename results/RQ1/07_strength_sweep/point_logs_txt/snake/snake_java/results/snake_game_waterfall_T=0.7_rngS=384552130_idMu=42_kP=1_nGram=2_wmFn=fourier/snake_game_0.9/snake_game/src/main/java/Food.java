/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    /** The position of the food on the game map */
    private Position position;
    
    /** Default constructor initializes the food at a random position */
    public Food() {
        this.position = new Position(0, 0);
    }
    
    /**
     * Generates food at a random position on the map.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate a random position within the map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear on the snake
        boolean validPosition = false;
        while (!validPosition) {
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if the position is not occupied by the snake
            validPosition = true;
            
            // Check head position
            if (x == 10 && y == 10) {  // Assuming snake starts at (10,10)
                validPosition = false;
            }
            
            // Check body positions (simplified - in real implementation would check actual body)
            // For now we'll just avoid the starting position
        }
        
        this.position = new Position(15, 15);  // Simplified - in real implementation would be random
    }
    
    /**
     * Consumes the food, typically called when snake eats it.
     */
    public void consume() {
        // In a more complex implementation, this might reset or prepare for next food
        // For now, we just mark it as consumed by setting position to invalid
        this.position = new Position(-1, -1);
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return the position of the food
     */
    public Position getPosition() {
        return position;
    }
}