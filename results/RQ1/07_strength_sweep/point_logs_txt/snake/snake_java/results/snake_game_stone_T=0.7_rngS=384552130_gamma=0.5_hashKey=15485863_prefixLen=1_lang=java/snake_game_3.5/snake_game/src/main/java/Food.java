/**
 * Food class represents the food item in the Snake game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    /**
     * Default constructor initializes the food at a random position.
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new food position on the map.
     * In a real implementation, this would place food at a random location
     * that doesn't collide with the snake's body.
     *
     * @param map the game map used to determine valid food positions
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a fixed position
        // In a real implementation, this would be randomized
        this.position[0] = 5;
        this.position[1] = 5;
    }
    
    /**
     * Consumes the food, which would typically trigger snake growth.
     * This method doesn't perform any action in this simplified version.
     */
    public void consume() {
        // In a real implementation, this might reset food position or trigger events
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{this.position[0], this.position[1]};
    }
}