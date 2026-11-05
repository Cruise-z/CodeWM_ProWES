/**
 * Food class represents the food entity in the game.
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
     * @param map The game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate random x and y coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure food doesn't appear at the same position as the snake
        // In a real implementation, we might want to check against snake body
        // For simplicity, we'll just generate a random position
        position[0] = (int) (Math.random() * maxX);
        position[1] = (int) (Math.random() * maxY);
    }
    
    /**
     * Gets the current position of the food.
     * 
     * @return An array containing [x, y] coordinates of the food
     */
    public int[] getPosition() {
        return position.clone();
    }
}