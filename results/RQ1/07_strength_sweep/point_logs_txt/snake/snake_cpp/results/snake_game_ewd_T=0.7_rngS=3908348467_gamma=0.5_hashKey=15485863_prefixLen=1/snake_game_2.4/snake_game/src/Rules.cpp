#include "Rules.h"

/**
 * @brief Construct a new Rules object
 */
Rules::Rules()
    : game_over_(false) {
}

/**
 * @brief Check for collisions between snake and map boundaries or itself
 * 
 * Determines if the snake has collided with the game map boundaries
 * or with its own body segments.
 * 
 * @param snake The snake object to check
 * @param map The game map to check against
 * @return true if collision occurred
 * @return false if no collision
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const Position& head_pos = snake.getHeadPosition();
    
    // Check if head is outside map boundaries
    if (!map.isInBounds(head_pos.x, head_pos.y)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding the head itself)
    const auto& snake_positions = snake.getPositions();
    for (std::size_t i = 1; i < snake_positions.size(); ++i) {
        if (snake_positions[i].x == head_pos.x && snake_positions[i].y == head_pos.y) {
            return true;
        }
    }
    
    // No collision detected
    return false;
}

/**
 * @brief Check if snake has consumed food
 * 
 * Determines if the snake's head is at the same position as the food.
 * 
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if food was consumed
 * @return false if no consumption occurred
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is not consumed and snake head is at the same position as food
    if (!food.isConsumed() && 
        snake.getHeadPosition().x == food.getPosition().x && 
        snake.getHeadPosition().y == food.getPosition().y) {
        return true;
    }
    
    return false;
}

/**
 * @brief Update game state based on current conditions
 * 
 * Handles the complete game state update cycle including:
 * - Checking for collisions
 * - Checking for food consumption
 * - Updating snake position
 * - Updating food status
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map to check against
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        game_over_ = true;
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake (this adds a new segment at the tail)
        snake.grow();
    }
}