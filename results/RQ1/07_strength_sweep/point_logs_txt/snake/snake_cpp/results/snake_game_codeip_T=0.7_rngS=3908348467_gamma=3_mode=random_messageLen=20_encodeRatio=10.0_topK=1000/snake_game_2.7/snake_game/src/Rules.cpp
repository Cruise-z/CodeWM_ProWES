#include "Rules.h"
#include <algorithm>

Rules::Rules()
    : game_over_(false) {
}

bool Rules::check_collision(const Position& head_position, const Map& map) const {
    // Check if the head position is outside the map boundaries
    return !map.is_valid_position(head_position);
}

bool Rules::check_food_consumption(const Position& snake_head, const Position& food_position) const {
    // Check if the snake head is at the same position as the food
    return (snake_head.x == food_position.x && snake_head.y == food_position.y);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // Check for collisions with walls or self
    if (check_collision(snake.get_position(), map) || snake.check_self_collision()) {
        game_over_ = true;
        return;
    }
    
    // Check if food is consumed
    if (check_food_consumption(snake.get_position(), food.get_position())) {
        snake.grow();
        food.consume();
        food.generate();
    }
}