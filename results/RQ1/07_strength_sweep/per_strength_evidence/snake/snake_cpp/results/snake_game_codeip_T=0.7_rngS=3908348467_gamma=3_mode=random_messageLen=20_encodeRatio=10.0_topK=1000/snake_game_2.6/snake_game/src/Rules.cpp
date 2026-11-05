#include "Rules.h"
#include <algorithm>

Rules::Rules() = default;

bool Rules::check_collision(const Position& head_position, const Map& map) const {
    // Check if snake head is outside the map boundaries
    if (!map.is_valid_position(head_position)) {
        return true;
    }
    
    // Check if snake collides with itself
    return check_self_collision(*reinterpret_cast<const Snake*>(this)); // This is a workaround for the circular dependency issue
}

bool Rules::check_food_consumption(const Position& snake_head, const Food& food) const {
    // Check if food is active and snake head is at the same position as food
    if (food.is_active()) {
        Position food_pos = food.get_position();
        return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
    }
    return false;
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions with walls or self
    Position head_pos = snake.get_position();
    if (check_collision(head_pos, map)) {
        // Game over condition handled by caller
        return;
    }
    
    // Check if snake ate food
    if (check_food_consumption(head_pos, food)) {
        snake.grow();
        food.consume();
        food.generate();
    }
    
    // Check self collision
    if (snake.check_self_collision()) {
        // Game over condition handled by caller
        return;
    }
}

bool Rules::check_self_collision(const Snake& snake) const {
    // This method should be called from within the Rules class context
    // For now, we'll directly access the snake's method
    return snake.check_self_collision();
}