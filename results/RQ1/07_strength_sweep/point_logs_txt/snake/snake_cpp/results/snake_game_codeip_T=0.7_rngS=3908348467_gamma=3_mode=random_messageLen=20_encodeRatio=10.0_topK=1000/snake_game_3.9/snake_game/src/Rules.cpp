#include "Rules.h"
#include <algorithm>
#include <stdexcept>

Rules::Rules() = default;

bool Rules::check_collision(const Position& head_position, const Map& map) const {
    // Check if snake head is outside map boundaries
    return !map.is_within_bounds(head_position);
}

bool Rules::check_food_consumption(const Position& snake_head, const Food& food) const {
    // Check if food is available and snake head is at the same position as food
    if (!food.is_available()) {
        return false;
    }
    
    Position food_position = food.get_position();
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check if snake has reached maximum length
    if (snake.get_length() >= MAX_SNAKE_LENGTH) {
        // In a real implementation, this might trigger a game over condition
        // For now, we'll just ignore it
    }
    
    // Check if food needs to be generated (if it was consumed)
    if (!food.is_available()) {
        food.generate();
    }
}