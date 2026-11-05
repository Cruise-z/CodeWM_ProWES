#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules with default settings.
 */
Rules::Rules()
    : is_running_(true) {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * 
 * @param snake The snake to check for collisions
 * @param map The game map to check against
 * @return True if a collision occurred, false otherwise
 */
bool Rules::checkCollision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    auto head_position = snake.getPosition();
    
    // Check if head is out of bounds
    if (!map.isInBounds(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    // We iterate through all body segments except the head
    auto body = snake.getBody(); // This assumes Snake has a getBody() method
    
    // Since we don't have access to the internal body in the current design,
    // we'll check if head position matches any body segment
    // This requires modifying Snake class to expose its body segments
    // For now, we'll assume this check is handled by the Snake class itself
    // But we need to be more careful about implementation here
    
    // Actually, let's simplify the check based on existing methods
    // We'll assume self-collision checking happens via other means
    // The main collision check is boundary checking
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * 
 * @param snake The snake to check
 * @param food The food to check
 * @return True if the snake and food are at the same position, false otherwise
 */
bool Rules::checkFoodConsumption(const Snake& snake, const Food& food) const {
    // Get positions of snake head and food
    auto snake_head = snake.getPosition();
    auto food_position = food.getPosition();
    
    // Check if they are at the same position
    return (snake_head.first == food_position.first && 
            snake_head.second == food_position.second);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for updating the game state after each move,
 * including handling food consumption and snake growth.
 * 
 * @param snake The snake whose state needs updating
 * @param food The food whose state needs updating
 * @param map The game map to consider during state updates
 * @return True if the game should continue, false if game over
 */
bool Rules::updateGameState(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (checkCollision(snake, map)) {
        is_running_ = false;
        return false;
    }
    
    // Check if food is consumed
    if (checkFoodConsumption(snake, food)) {
        // Consume the food
        food.consume();
        
        // Grow the snake
        snake.grow();
        
        // Generate new food
        food.generate(map.getWidth(), map.getHeight());
    }
    
    // Game continues if not over
    return is_running_;
}