#include "Rules.h"
#include <algorithm>

Rules::Rules() {
    // Private constructor to prevent instantiation
}

bool Rules::check_self_collision(const Snake& snake, const Map& map) {
    Position head = snake.get_position();
    
    // Check if head collides with any body segment (excluding the head itself)
    for (size_t i = 1; i < snake.get_length(); ++i) {
        // We need to access the body positions, but the current interface doesn't expose them
        // For now, we'll rely on the snake's own method to check collision
        // This assumes Snake::check_self_collision() is properly implemented
        return snake.check_self_collision();
    }
    
    return false;
}

bool Rules::check_wall_collision(const Snake& snake, const Map& map) {
    Position head = snake.get_position();
    return !map.is_valid_position(head);
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) {
    if (!food.is_active()) {
        return false;
    }
    
    Position snake_head = snake.get_position();
    Position food_pos = food.get_position();
    
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map, bool& is_game_over) {
    // Check for collisions
    if (check_wall_collision(snake, map) || check_self_collision(snake, map)) {
        is_game_over = true;
        return;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        snake.grow();
        food.consume();
        // Generate new food after consumption
        food.generate();
    }
}