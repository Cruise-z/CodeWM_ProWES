/**
 * Food class represents the food entity in the game.
 * It handles food generation at random positions and consumption by the snake.
 */
public class Food {
    // Position of the food represented as [x, y] coordinates
    private int[] position;
    
    // Default size of the food for rendering purposes
    private static final int SIZE = 1;
    
    /**
     * Generates food at a random position on the map, ensuring it doesn't
     * overlap with the snake's body.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        // Generate random coordinates within map boundaries
        int maxX = map.getWidth() - 1;
        int maxY = map.getHeight() - 1;
        
        // Keep generating until we find a valid position
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random x and y coordinates
            int x = (int) (Math.random() * maxX);
            int y = (int) (Math.random() * maxY);
            
            // Check if this position is already occupied by the snake
            validPosition = !isPositionOccupied(x, y, map);
            
            // If valid, set the food position
            if (validPosition) {
                this.position = new int[]{x, y};
            }
        }
    }
    
    /**
     * Checks if a given position is currently occupied by the snake.
     *
     * @param x the x-coordinate to check
     * @param y the y-coordinate to check
     * @param map the game map containing snake information
     * @return true if the position is occupied, false otherwise
     */
    private boolean isPositionOccupied(int x, int y, Map map) {
        // Get the snake's body segments
        int[][] snakeBody = map.getSnake().getBody();
        
        // Check each segment of the snake
        for (int[] segment : snakeBody) {
            if (segment[0] == x && segment[1] == y) {
                return true;
            }
        }
        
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
    
    /**
     * Gets the size of the food.
     *
     * @return the size of the food
     */
    public int getSize() {
        return SIZE;
    }
}