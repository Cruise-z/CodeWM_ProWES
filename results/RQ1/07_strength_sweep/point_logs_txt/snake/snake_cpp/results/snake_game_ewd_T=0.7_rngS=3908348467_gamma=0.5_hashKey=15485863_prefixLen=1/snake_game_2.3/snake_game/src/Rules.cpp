#include "Rules.h"

/**
 * @brief Construct a new Rules object
 * 
 * Initializes the rules manager with default settings.
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Check for collisions between snake and map boundaries
 * 
 * Determines if the snake has collided with the game map boundaries.
 * 
 * @param snake The snake object to check
 * @param map The game map to check against
 * @return true if collision occurred with map boundaries
 * @return false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the head position of the snake
    const Position& head_pos = snake.getHeadPosition();
    
    // Check if head position is within map bounds
    return !map.isInBounds(head_pos.x, head_pos.y);
}

/**
 * @brief Check if snake has consumed food
 * 
 * Determines if the snake's head is at the same position as the food.
 * 
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if snake has consumed food
 * @return false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get the head position of the snake
    const Position& head_pos = snake.getHeadPosition();
    
    // Get the position of the food
    const Position& food_pos = food.getPosition();
    
    // Check if snake head is at the same position as food
    return (head_pos.x == food_pos.x && head_pos.y == food_pos.y);
}

/**
 * @brief Update game state based on current conditions
 * 
 * Applies all necessary state updates including snake movement,
 * food consumption, and potential game over conditions.
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map to check against
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions with map boundaries
    if (checkCollision(snake, map)) {
        game_over_ = true;
        return;
    }
    
    // Check if snake has consumed food
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(snake, map.getWidth(), map.getHeight());
    }
}