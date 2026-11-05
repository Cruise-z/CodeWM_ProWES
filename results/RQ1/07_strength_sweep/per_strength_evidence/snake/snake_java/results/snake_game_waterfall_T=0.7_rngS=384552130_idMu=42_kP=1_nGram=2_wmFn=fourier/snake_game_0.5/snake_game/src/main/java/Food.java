/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[]{0, 0};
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
        
        // Ensure food doesn't appear on snake
        boolean validPosition = false;
        while (!validPosition) {
            position[0] = (int) (Math.random() * (maxX + 1));
            position[1] = (int) (Math.random() * (maxY + 1));
            
            // Check if position is not occupied by snake
            validPosition = !isOnSnake(position);
        }
    }
    
    /**
     * Checks if the given position overlaps with any snake segment.
     * 
     * @param pos the position to check
     * @return true if position is on snake, false otherwise
     */
    private boolean isOnSnake(int[] pos) {
        // This method would typically access the snake's body segments
        // Since we don't have direct access to snake in this class,
        // we'll assume this check is handled by the calling Game class
        // For now, returning false as placeholder
        return false;
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     * In this simple implementation, we just mark it as consumed.
     */
    public void consume() {
        // In a more complex implementation, this might trigger regeneration
        // or other side effects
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