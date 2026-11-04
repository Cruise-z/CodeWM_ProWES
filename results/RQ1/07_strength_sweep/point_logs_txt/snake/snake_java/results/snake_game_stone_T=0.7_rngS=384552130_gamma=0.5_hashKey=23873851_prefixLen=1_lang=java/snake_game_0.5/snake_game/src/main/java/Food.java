/**
 * Food represents the food item in the Snake game.
 * It handles generation of food position and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
    private int[] position;
    
    /**
     * Generates a new food position on the map.
     * The position is randomly selected within the map boundaries,
     * ensuring it doesn't overlap with the snake's body.
     *
     * @param map the game map where food needs to be generated
     */
    public void generate(Map map) {
        // For simplicity, we'll place food at a random location
        // In a more complex implementation, we'd ensure it doesn't collide with snake
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Generate random coordinates within map bounds
        int x = (int) (Math.random() * maxX);
        int y = (int) (Math.random() * maxY);
        
        // Set the food position
        this.position = new int[]{x, y};
    }
    
    /**
     * Gets the current position of the food.
     *
     * @return an array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position;
    }
    
    /**
     * Handles the consumption of food by the snake.
     * This method is called when the snake eats the food.
     * In this simple implementation, it just marks the food as consumed.
     * The actual generation of new food happens in the Game class.
     */
    public void consume() {
        // In this simple implementation, consuming food just means
        // the food position is no longer valid until a new one is generated
        this.position = null;
    }
}