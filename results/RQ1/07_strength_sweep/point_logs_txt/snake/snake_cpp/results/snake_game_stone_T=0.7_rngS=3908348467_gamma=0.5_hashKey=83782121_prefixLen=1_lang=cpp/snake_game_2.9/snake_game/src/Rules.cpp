#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rule engine with default settings.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Checks if the snake has collided with the map boundaries or itself.
 * 
 * @param snake The snake entity to check.
 * @param map The game map to check against.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    int snakeX = snake.getX();
    int snakeY = snake.getY();
    
    // Check if snake is out of bounds
    if (!map.isInBounds(snakeX, snakeY)) {
        return true;
    }
    
    // For simplicity, we're not implementing self-collision detection
    // In a full implementation, this would check if the snake's head
    // collides with any of its body segments
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake entity to check.
 * @param food The food entity to check against.
 * @return True if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    return (snake.getX() == food.getX() && snake.getY() == food.getY());
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles state transitions such as growing the snake
 * when food is consumed and ending the game when collisions occur.
 * 
 * @param snake The snake entity to update.
 * @param food The food entity to update.
 * @param map The game map to check against.
 * @return True if the game should continue, false if the game is over.
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) const {
    // Check for collisions first
    if (checkCollision(snake, map)) {
        return false;  // Game over due to collision
    }
    
    // Check for food consumption
    if (checkFoodConsumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // If no collision and no game over condition, continue the game
    return true;
}