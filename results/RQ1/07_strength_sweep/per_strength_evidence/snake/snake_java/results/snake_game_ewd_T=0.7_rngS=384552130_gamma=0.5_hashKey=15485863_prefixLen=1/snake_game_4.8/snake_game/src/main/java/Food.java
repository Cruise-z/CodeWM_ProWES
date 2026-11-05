/**
 * Food class represents the food item in the Snake game.
 * It handles the generation and consumption of food items.
 */
public class Food {
    // Position of the food item on the game map
    private int[] position;
    
    // Default size of the food item
    private static final int SIZE = 1;
    
    /**
     * Default constructor for the Food class.
     * Initializes the food with a default position.
     */
    public Food() {
        this.position = new int[2];
        // Initialize to a default position
        this.position[0] = -1;
        this.position[1] = -1;
    }
    
    /**
     * Generates a new food item at a random valid position on the map.
     * 
     * @param map the game map where the food will be generated
     */
    public void generate(Map map) {
        // Generate random coordinates within the map bounds
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Simple random generation (in a real implementation, this would be more sophisticated)
        this.position[0] = (int) (Math.random() * maxX);
        this.position[1] = (int) (Math.random() * maxY);
    }
    
    /**
     * Consumes the food item when the snake eats it.
     * Typically called when the snake's head position matches the food position.
     */
    public void consume() {
        // Reset position to invalid state after consumption
        this.position[0] = -1;
        this.position[1] = -1;
    }
    
    /**
     * Gets the current position of the food item.
     * 
     * @return an array containing x and y coordinates of the food
     */
    public int[] getPosition() {
        return new int[]{this.position[0], this.position[1]};
    }
}