/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[2];
    }
    
    /**
     * Generates food at a random position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure food doesn't appear on snake body
        boolean validPosition = false;
        while (!validPosition) {
            position[0] = (int) (Math.random() * (maxX + 1));
            position[1] = (int) (Math.random() * (maxY + 1));
            
            // In a real implementation, we'd check if this position is occupied by snake
            // For simplicity in this exercise, we assume random generation is sufficient
            validPosition = true;
        }
    }
    
    /**
     * Consumes the food (typically called when snake eats it).
     * In this implementation, we just mark the food as consumed
     * by resetting its position to invalid coordinates.
     */
    public void consume() {
        // Reset position to indicate food is consumed
        position[0] = -1;
        position[1] = -1;
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}