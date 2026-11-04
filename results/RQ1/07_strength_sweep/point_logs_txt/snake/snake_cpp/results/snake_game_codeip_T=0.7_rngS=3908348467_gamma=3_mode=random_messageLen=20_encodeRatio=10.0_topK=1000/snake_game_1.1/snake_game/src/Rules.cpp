#include "Rules.h"
#include <algorithm>

bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Check if snake is outside the map boundaries
    if (is_snake_outside_map(snake, map)) {
        return true;
    }
    
    // Check if snake collides with itself
    if (is_snake_colliding_with_self(snake)) {
        return true;
    }
    
    return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    const Position& snake_head = snake.get_position();
    const Position& food_position = food.get_position();
    
    return snake_head == food_position;
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // This function could be used to update game state in a more complex implementation
    // For now, it's a placeholder that could be extended
}

bool Rules::is_snake_outside_map(const Snake& snake, const Map& map) const {
    const Position& head = snake.get_position();
    return !map.is_inside(head);
}

bool Rules::is_snake_colliding_with_self(const Snake& snake) const {
    const std::vector<Position> body = snake.get_body();
    const Position& head = body.front();
    
    // Check if head collides with any part of the body (excluding head itself)
    return std::any_of(body.begin() + 1, body.end(), 
                       [&head](const Position& pos) { return pos == head; });
}