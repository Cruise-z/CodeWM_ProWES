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
    : game_over_(false) {
}

/**
 * @brief Checks if the snake has collided with the boundaries or itself.
 * 
 * @param snake Reference to the snake entity to check for collisions.
 * @param map Reference to the game map to check boundary collisions.
 * @return True if a collision has occurred; false otherwise.
 */
bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake head is out of bounds
    if (map.is_out_of_bounds(snake.get_head_position())) {
        return true;
    }
    
    // Check if snake has collided with itself
    if (snake.check_self_collision()) {
        return true;
    }
    
    return false;
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity to check against food position.
 * @param food Reference to the food entity to check against snake head.
 * @return True if the snake head is at the same position as the food; false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (food.is_consumed()) {
        return false;
    }
    
    const auto& snake_head = snake.get_head_position();
    const auto& food_pos = food.get_position();
    
    return (snake_head[0] == food_pos[0] && snake_head[1] == food_pos[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method handles the logic for advancing the game state,
 * such as growing the snake when food is consumed or ending the game
 * when a collision occurs.
 * 
 * @param snake Reference to the snake entity whose state may change.
 * @param food Reference to the food entity whose state may change.
 * @param map Reference to the game map for boundary checks.
 * @return True if the game should continue; false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions
    if (check_collision(snake, map)) {
        game_over_ = true;
        return false;
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
    
    return !game_over_;
}