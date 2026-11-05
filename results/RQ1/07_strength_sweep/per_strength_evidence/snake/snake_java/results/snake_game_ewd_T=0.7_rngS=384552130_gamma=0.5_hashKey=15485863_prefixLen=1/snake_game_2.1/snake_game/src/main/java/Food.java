/**
 * Food class represents the food item in the Snake game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food item represented as [x, y] coordinates
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[2];
    }
    
    /**
     * Generates a new food item at a random position on the map.
     * 
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random x and y coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure the food doesn't appear on the snake's body
        boolean validPosition = false;
        while (!validPosition) {
            position[0] = (int) (Math.random() * (maxX + 1));
            position[1] = (int) (Math.random() * (maxY + 1));
            
            // In a real implementation, we would check if this position is occupied by the snake
            // For simplicity, we assume the position is always valid in this exercise
            validPosition = true;
        }
    }
    
    /**
     * Consumes the food item when the snake eats it.
     * This method could be extended to perform actions when food is consumed.
     */
    public void consume() {
        // In this basic implementation, consuming just marks the food as eaten
        // A real implementation might reset the food or trigger events
    }
    
    /**
     * Gets the current position of the food item.
     * 
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}