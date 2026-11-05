/**
 * Food class represents the food item in the game.
 * It handles food generation and consumption mechanics.
 */
public class Food {
    // Position of the food on the game map
    private int[] position;
    
    // Game map reference for boundary checking
    private Map map;

    /**
     * Constructor initializes the food with a null position.
     */
    public Food() {
        this.position = null;
    }

    /**
     * Generates food at a random position on the map that doesn't collide with snake.
     *
     * @param map the game map where food will be generated
     */
    public void generate(Map map) {
        this.map = map;
        
        // Generate a random position until it's not occupied by snake
        boolean validPosition = false;
        while (!validPosition) {
            // Generate random coordinates within map boundaries
            int x = (int) (Math.random() * map.getWidth());
            int y = (int) (Math.random() * map.getHeight());
            
            // Check if position is valid (not occupied by snake)
            validPosition = true;
            
            // Check against snake body segments
            for (int[] segment : map.getSnakeBody()) {
                if (segment[0] == x && segment[1] == y) {
                    validPosition = false;
                    break;
                }
            }
            
            // If position is valid, set it
            if (validPosition) {
                this.position = new int[]{x, y};
            }
        }
    }

    /**
     * Consumes the food by removing its position.
     * This method is called when snake eats the food.
     */
    public void consume() {
        this.position = null;
    }

    /**
     * Gets the current position of the food.
     *
     * @return array containing x and y coordinates of the food, or null if not generated
     */
    public int[] getPosition() {
        return this.position;
    }
}