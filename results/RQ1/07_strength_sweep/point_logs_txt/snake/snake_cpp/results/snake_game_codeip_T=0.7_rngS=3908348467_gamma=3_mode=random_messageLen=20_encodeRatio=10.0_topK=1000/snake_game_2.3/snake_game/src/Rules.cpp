#include "Rules.h"
#include <algorithm>

Rules::Rules(const Snake& snake, const Food& food, const Map& map)
    : snake_(snake),
      food_(food),
      map_(map),
      game_state_(GameState::RUNNING) {}

bool Rules::check_collision(const Snake& snake, const Map& map) const {
    // Get the snake's head position
    const auto& snake_positions = snake.get_position();
    if (snake_positions.empty()) {
        return false;
    }
    
    Position head = snake_positions.front();
    
    // Check if head collides with boundaries
    if (!map.is_valid_position(head)) {
        return true;
    }
    
    // Check if head collides with body (excluding the head itself)
    for (size_t i = 1; i < snake_positions.size(); ++i) {
        if (head == snake_positions[i]) {
            return true;
        }
    }
    
    return false;
}

bool Rules::check_food_consumption(const Snake& snake, const Food& food) const {
    // Get the snake's head position
    const auto& snake_positions = snake.get_position();
    if (snake_positions.empty()) {
        return false;
    }
    
    Position head = snake_positions.front();
    
    // Check if the head position matches the food position
    return head == food.get_position();
}

GameState Rules::update_game_state(const Snake& snake, const Food& food, const Map& map) const {
    // Check for collisions
    if (check_collision(snake, map)) {
        return GameState::GAME_OVER;
    }
    
    // Check for food consumption
    if (check_food_consumption(snake, food)) {
        return GameState::RUNNING;
    }
    
    return GameState::RUNNING;
}

GameState Rules::get_game_state() const {
    return game_state_;
}

void Rules::reset_game_state() {
    game_state_ = GameState::RUNNING;
}