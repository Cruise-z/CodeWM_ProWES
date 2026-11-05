#include "Rules.h"
#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <utility>

/**
 * @brief Constructs a new Rules instance.
 * 
 * Initializes the rules engine with default settings for game logic.
 */
Rules::Rules() {
    // No initialization required for this implementation
}

/**
 * @brief Checks if the snake has collided with the map boundaries.
 * 
 * @param snake Reference to the snake entity to check.
 * @param map Reference to the game map to check against.
 * @return True if the snake's head has hit a boundary, false otherwise.
 */
bool Rules::check_boundary_collision(const Snake& snake, const Map& map) const {
    auto head_position = snake.get_head_position();
    if (head_position.empty()) {
        return false;  // No head position, so no collision
    }
    
    // Convert to pair for boundary checking
    std::pair<int, int> position(head_position[0], head_position[1]);
    return map.is_boundary_collision(position);
}

/**
 * @brief Checks if the snake has collided with itself.
 * 
 * @param snake Reference to the snake entity to check.
 * @return True if the snake's head has intersected with any of its body segments, false otherwise.
 */
bool Rules::check_self_collision(const Snake& snake) const {
    return snake.check_self_collision();
}

/**
 * @brief Checks if the snake has consumed food.
 * 
 * @param snake Reference to the snake entity to check.
 * @param food Reference to the food entity to check.
 * @return True if the snake's head is at the same position as the food, false otherwise.
 */
bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    if (food.is_consumed()) {
        return false;  // Already consumed
    }
    
    auto snake_head = snake.get_head_position();
    auto food_position = food.get_position();
    
    if (snake_head.empty() || food_position.empty()) {
        return false;  // No positions to compare
    }
    
    // Compare positions
    return (snake_head[0] == food_position[0] && snake_head[1] == food_position[1]);
}

/**
 * @brief Updates the game state based on current conditions.
 * 
 * This method evaluates whether the game should continue or end based on
 * collision checks and other game conditions.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 * @param game_over Reference to a boolean flag that indicates if the game has ended.
 * @return True if the game state was updated, false otherwise.
 */
bool Rules::update_game_state(const Snake& snake, const Food& food, const Map& map, bool& game_over) const {
    // Check for boundary collision
    if (check_boundary_collision(snake, map)) {
        game_over = true;
        return true;
    }
    
    // Check for self collision
    if (check_self_collision(snake)) {
        game_over = true;
        return true;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        // Consume the food
        const_cast<Food&>(food).consume();
        return true;
    }
    
    return false;  // No state change
}

/**
 * @brief Determines if the game is over.
 * 
 * @param snake Reference to the snake entity.
 * @param food Reference to the food entity.
 * @param map Reference to the game map.
 * @param game_over Reference to a boolean flag that indicates if the game has ended.
 * @return True if the game is over (either due to collision or other conditions), false otherwise.
 */
bool Rules::is_game_over(const Snake& snake, const Food& food, const Map& map, const bool& game_over) const {
    if (game_over) {
        return true;
    }
    
    return check_boundary_collision(snake, map) || check_self_collision(snake);
}