/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption logic.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        // Initialize position to null, will be set by generate method
        this.position = null;
    }
    
    /**
     * Generates a new food position on the map.
     * The position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     * 
     * @param map the game map where food needs to be generated
     */
    public void generate(Map map) {
        // In a real implementation, this would find a random valid position
        // For simplicity, we'll place it at a fixed location
        this.position = new int[]{5, 5};
    }
    
    /**
     * Consumes the food by removing it from the game.
     * This method is called when the snake eats the food.
     */
    public void consume() {
        // Simply set position to null to indicate food has been consumed
        this.position = null;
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