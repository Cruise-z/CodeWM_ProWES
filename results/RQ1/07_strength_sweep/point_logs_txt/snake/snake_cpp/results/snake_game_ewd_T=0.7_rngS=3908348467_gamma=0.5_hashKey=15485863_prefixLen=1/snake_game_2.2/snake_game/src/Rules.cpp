#include "Rules.h"
#include <algorithm>
#include <stdexcept>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() : is_running_(true) {
}

/**
 * @brief Check for collisions between snake and game boundaries/map
 * 
 * Evaluates whether the snake's head position is outside the valid
 * game map boundaries or collides with its own body segments.
 * 
 * @param snake The snake object to check for collisions
 * @param map The game map to check against
 * @return true if collision detected, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    if (!is_running_) {
        return true;
    }

    // Get snake head position
    const Position& head = snake.getHeadPosition();
    
    // Check boundary collision
    if (!map.isInBounds(head.x, head.y)) {
        return true;
    }
    
    // Check self collision (skip head segment)
    const auto& positions = snake.getPositions();
    for (std::size_t i = 1; i < positions.size(); ++i) {
        if (positions[i].x == head.x && positions[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if snake has consumed food
 * 
 * Determines whether the snake's head is currently positioned at
 * the same location as the food item.
 * 
 * @param snake The snake object to check
 * @param food The food object to check against
 * @return true if food is consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    if (food.isConsumed()) {
        return false;
    }
    
    const Position& head = snake.getHeadPosition();
    const Position& food_pos = food.getPosition();
    
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Update game state based on current conditions
 * 
 * This method orchestrates the necessary state updates including:
 * - Checking for collisions
 * - Checking for food consumption
 * - Updating snake position and growth
 * - Regenerating food when consumed
 * 
 * @param snake The snake object to update
 * @param food The food object to update
 * @param map The game map to use for boundary checking
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // In a real implementation, this would handle input processing
    // For now, we just check the conditions
    
    // Check for collisions
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        snake.grow();
        food.consume();
    }
}