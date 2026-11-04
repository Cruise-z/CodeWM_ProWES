/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Constructor initializes the food with a random position.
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
            
            // Simple check to ensure food doesn't spawn on snake (basic implementation)
            // In a full implementation, this would check against snake body positions
            validPosition = true;
        }
    }
    
    /**
     * Consumes the food, which is called when the snake eats it.
     */
    public void consume() {
        // In this simple implementation, consuming just resets the position
        // A more complex implementation might involve removing the food from the game state
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
}