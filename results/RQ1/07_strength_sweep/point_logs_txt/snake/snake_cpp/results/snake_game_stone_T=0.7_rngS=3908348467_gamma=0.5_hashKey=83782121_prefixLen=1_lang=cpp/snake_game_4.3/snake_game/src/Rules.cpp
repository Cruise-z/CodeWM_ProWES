#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() {
    // No initialization needed for current implementation
}

/**
 * @brief Check if the snake has collided with itself or boundaries
 * 
 * @param snake Reference to the snake entity
 * @param map Reference to the game map
 * @return true if collision occurred
 * @return false if no collision
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    int snake_x = snake.getX();
    int snake_y = snake.getY();
    
    // Check boundary collision
    if (snake_x < 0 || snake_x >= map.getWidth() || 
        snake_y < 0 || snake_y >= map.getHeight()) {
        return true;
    }
    
    // For simplicity, assume no self-collision in this basic implementation
    // In a full implementation, this would check if snake head hits any part of its body
    return false;
}

/**
 * @brief Check if the snake has consumed food
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @return true if snake head is at same position as food
 * @return false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

/**
 * @brief Update game state based on current conditions
 * 
 * This method handles state transitions such as growing the snake
 * when food is consumed and updating game over conditions.
 * 
 * @param snake Reference to the snake entity
 * @param food Reference to the food entity
 * @param map Reference to the game map
 * @return true if game should continue
 * @return false if game is over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food at a random position
        // For simplicity, placing at a fixed position in this basic implementation
        food.generate(10, 10);
    }
    
    // Check for collisions
    if (checkCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    return true;  // Game continues
}