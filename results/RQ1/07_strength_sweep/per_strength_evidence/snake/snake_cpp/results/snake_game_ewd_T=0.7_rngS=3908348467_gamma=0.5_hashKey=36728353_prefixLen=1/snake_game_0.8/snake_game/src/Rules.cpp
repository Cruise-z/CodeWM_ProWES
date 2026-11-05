#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules()
    : score_(0) {
}

/**
 * @brief Checks if the snake has collided with boundaries or itself.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check against.
 * @return True if collision detected, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (!map.isInBounds(snake.getPosition())) {
        return true;
    }
    
    // Check if snake collides with itself
    const auto& body = snake.getBody();
    if (body.size() < 2) {
        return false;
    }
    
    // Get the head position
    auto head = snake.getPosition();
    
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < body.size(); ++i) {
        if (head == body[i]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake entity to check.
 * @param food The food entity to check.
 * @return True if food is consumed, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Food must be available to be consumed
    if (!food.isAvailable()) {
        return false;
    }
    
    // Check if snake head is at the same position as food
    return snake.getPosition() == food.getPosition();
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as:
 * - Snake growth after food consumption
 * - Game over conditions
 * - Score updates (if applicable)
 * 
 * @param snake The snake entity to update.
 * @param food The food entity to update.
 * @param map The game map to check.
 * @return True if game should continue, false if game over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions first
    if (checkCollision(snake, map)) {
        return false; // Game over on collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
        
        // Increment score
        score_ += default_score_increment_;
        
        // Generate new food at a random location (simplified)
        // In a real implementation, this would be more sophisticated
        // For now, we'll place it at a fixed location for testing consistency
        food.generate({10, 10});
    }
    
    // Game continues if no collision occurred
    return true;
}