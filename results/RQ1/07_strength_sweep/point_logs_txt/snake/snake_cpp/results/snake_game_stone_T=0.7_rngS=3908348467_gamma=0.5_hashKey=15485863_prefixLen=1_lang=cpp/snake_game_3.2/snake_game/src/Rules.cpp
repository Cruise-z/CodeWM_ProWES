#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check against.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the head position of the snake
    auto headPosition = snake.getHeadPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(headPosition)) {
        return true;
    }
    
    // Check if snake collides with itself
    // Get all positions of the snake
    auto snakePositions = snake.getPositions();
    
    // Iterate through all positions except the head
    for (size_t i = 1; i < snakePositions.size(); ++i) {
        if (snakePositions[i] == headPosition) {
            return true;
        }
    }
    
    // No collision detected
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake entity.
 * @param food The food entity.
 * @return True if the snake's head position matches the food position, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is active (not consumed)
    if (!food.isActive()) {
        return false;
    }
    
    // Get the head position of the snake
    auto headPosition = snake.getHeadPosition();
    
    // Get the position of the food
    auto foodPosition = food.getPosition();
    
    // Check if snake head position matches food position
    return headPosition == foodPosition;
}

/**
 * @brief Updates the game state based on the current snake and food positions.
 * 
 * This method handles the logic for snake growth when food is consumed
 * and marks the food as consumed.
 * 
 * @param snake The snake entity.
 * @param food The food entity.
 * @param map The game map.
 * @return True if the game state was updated successfully, false otherwise.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check if food was consumed
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
        
        return true;
    }
    
    // No state update needed
    return false;
}