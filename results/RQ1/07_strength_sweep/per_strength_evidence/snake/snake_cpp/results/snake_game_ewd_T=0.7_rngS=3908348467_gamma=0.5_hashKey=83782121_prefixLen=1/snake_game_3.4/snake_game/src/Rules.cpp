#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings.
 */
Rules::Rules() {
    // Default constructor - no additional initialization needed
}

/**
 * @brief Checks if the snake has collided with the map boundary.
 * 
 * @param snake Reference to the snake entity to check.
 * @param map Reference to the game map to check against.
 * @return True if the snake's head is outside the map boundaries; false otherwise.
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    const auto head_position = snake.get_head_position();
    if (head_position.empty()) {
        return true; // No head position means invalid state
    }
    
    const std::pair<int, int> head_pair(head_position[0], head_position[1]);
    return map.is_boundary_collision(head_pair);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake Reference to the snake entity to check.
 * @return True if the snake's head has intersected with any of its body segments; false otherwise.
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.check_self_collision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @return True if the snake's head position matches the food position; false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (!food.is_active()) {
        return false;
    }
    
    const auto snake_head = snake.get_head_position();
    const auto food_position = food.get_position();
    
    if (snake_head.empty() || food_position.empty()) {
        return false;
    }
    
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method evaluates all game rules and determines if the game should continue
 * or end. It also handles actions like growing the snake when food is consumed.
 * 
 * @param snake Reference to the snake entity to potentially grow.
 * @param food Reference to the food entity to possibly consume.
 * @param map Reference to the game map for boundary checks.
 * @return True if the game should continue; false if the game is over.
 */
bool Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for boundary collision
    if (check_boundary_collision(snake, map)) {
        return false; // Game over due to boundary collision
    }
    
    // Check for self collision
    if (check_self_collision(snake)) {
        return false; // Game over due to self collision
    }
    
    // Check if food was consumed
    if (check_food_consumption(snake, food)) {
        // Grow the snake
        snake.grow();
        
        // Consume the food
        food.consume();
    }
    
    // Game continues
    return true;
}