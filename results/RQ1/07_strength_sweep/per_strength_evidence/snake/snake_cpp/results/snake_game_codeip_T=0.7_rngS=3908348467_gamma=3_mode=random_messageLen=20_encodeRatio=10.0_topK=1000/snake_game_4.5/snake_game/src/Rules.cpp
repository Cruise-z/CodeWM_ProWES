#include "Rules.h"

Rules::Rules() {
    // Constructor implementation
}

bool Rules::check_collision(const Position& head, const Map& map) const {
    // Check if the snake's head is outside the map boundaries
    return !map.is_within_bounds(head);
}

bool Rules::check_food_consumption(const Position& snake_head, const Position& food_pos) const {
    // Check if snake head position matches food position
    return (snake_head.x == food_pos.x && snake_head.y == food_pos.y);
}

void Rules::update_game_state(Snake& snake, Food& food, const Map& map) {
    // This method could be used to update game state
    // For now, it's a placeholder that doesn't perform any action
    // In a more complex implementation, this might handle scoring, speed changes, etc.
}