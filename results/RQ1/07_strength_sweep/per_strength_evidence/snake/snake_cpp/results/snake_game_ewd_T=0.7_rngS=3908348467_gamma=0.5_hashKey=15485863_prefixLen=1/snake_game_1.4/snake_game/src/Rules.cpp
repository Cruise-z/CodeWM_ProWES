#include "Rules.h"
#include <algorithm>

/**
 * @brief Constructs a new Rules instance.
 */
Rules::Rules() {
}

/**
 * @brief Checks if the snake has collided with itself or the map boundaries.
 * @param snake The snake entity to check for collisions.
 * @param map The game map to check against.
 * @return True if a collision occurred, false otherwise.
 */
bool Rules::CheckCollision(const Snake& snake, const Map& map) const {
    // Get snake head position
    auto head_pos = snake.GetPosition();
    
    // Check if head is within map bounds
    if (!map.IsWithinBounds(head_pos[0], head_pos[1])) {
        return true;
    }
    
    // Check if snake collides with itself
    // Iterate through all body segments except the head
    auto body = snake.GetBody(); // Assuming Snake has a GetBody method
    for (size_t i = 1; i < body.size(); ++i) {
        if (body[i][0] == head_pos[0] && body[i][1] == head_pos[1]) {
            return true;
        }
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed the food.
 * @param snake The snake entity.
 * @param food The food entity.
 * @return True if the snake has consumed the food, false otherwise.
 */
bool Rules::CheckFoodConsumption(const Snake& snake, const Food& food) const {
    // Check if food is not consumed
    if (food.IsConsumed()) {
        return false;
    }
    
    // Get snake head position and food position
    auto snake_pos = snake.GetPosition();
    auto food_pos = food.GetPosition();
    
    // Simple proximity check - snake head must be at same position as food
    return (snake_pos[0] == food_pos[0] && snake_pos[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * @param snake The snake entity to potentially update.
 * @param food The food entity to potentially update.
 * @param map The game map.
 */
void Rules::UpdateGameState(Snake& snake, Food& food, const Map& map) {
    // This method could be extended to handle more complex game state updates
    // For now, it's a placeholder for potential future enhancements
    
    // Example of possible future extensions:
    // - Score tracking
    // - Level progression
    // - Power-up logic
    // - Game over conditions
    
    // Currently does nothing, but maintains interface consistency
}