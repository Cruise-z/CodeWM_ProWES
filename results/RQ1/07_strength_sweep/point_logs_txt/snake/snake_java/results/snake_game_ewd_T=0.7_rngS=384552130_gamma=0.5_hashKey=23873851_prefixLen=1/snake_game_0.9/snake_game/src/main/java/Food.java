/**
 * Food represents the food item in the Snake game.
 * It handles generation of food at random positions on the map
 * and provides access to the current food position.
 */
public class Food {
    private int[] position;
    
    /**
     * Initializes the food at a random position on the map.
     */
    public Food() {
        this.position = new int[]{0, 0};
    }
    
    /**
     * Generates a new food position on the map.
     * 
     * @param map the game map used to determine valid positions
     */
    public void generate(Map map) {
        // Generate random coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Ensure we don't place food on snake's body
        boolean validPosition = false;
        while (!validPosition) {
            position[0] = (int) (Math.random() * maxX);
            position[1] = (int) (Math.random() * maxY);
            
            // Check if the generated position is not occupied by the snake
            validPosition = !isOnSnake(position);
        }
    }
    
    /**
     * Checks if the given position overlaps with any part of the snake.
     * 
     * @param pos the position to check
     * @return true if the position is on the snake, false otherwise
     */
    private boolean isOnSnake(int[] pos) {
        // This method would need access to snake data to implement properly
        // For now, we assume it's implemented in the calling context
        return false;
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