#include "Rules.h"
#include <algorithm>

/**
 * @brief Construct a new Rules object
 */
Rules::Rules() : is_running_(true) {}

/**
 * @brief Check for collisions between snake and game boundaries/walls
 * 
 * Determines if the snake has collided with the game map boundaries
 * or with itself.
 * 
 * @param snake Current snake object
 * @param map Game map for boundary checking
 * @return true if collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    Position head = snake.getHeadPosition();
    
    // Check if head is outside map boundaries
    if (!map.isInBounds(head)) {
        return true;
    }
    
    // Check if head collides with any body segment (excluding head itself)
    const auto& body = snake.getBody();
    for (std::size_t i = 1; i < body.size(); ++i) {
        if (body[i].x == head.x && body[i].y == head.y) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Check if snake has consumed food
 * 
 * Determines if the snake's head is currently at the same position
 * as the food.
 * 
 * @param snake Current snake object
 * @param food Current food object
 * @return true if food was consumed, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is available and snake head is at food position
    if (!food.isAvailable()) {
        return false;
    }
    
    Position head = snake.getHeadPosition();
    Position food_pos = food.getPosition();
    
    return (head.x == food_pos.x && head.y == food_pos.y);
}

/**
 * @brief Update game state based on current conditions
 * 
 * This method orchestrates the necessary state updates including:
 * - Checking for collisions
 * - Checking for food consumption
 * - Growing the snake if food was consumed
 * - Regenerating food if needed
 * 
 * @param snake Reference to the snake object to update
 * @param food Reference to the food object to update
 * @param map Reference to the game map for boundary checking
 */
void Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return;
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight(), snake);
    }
}