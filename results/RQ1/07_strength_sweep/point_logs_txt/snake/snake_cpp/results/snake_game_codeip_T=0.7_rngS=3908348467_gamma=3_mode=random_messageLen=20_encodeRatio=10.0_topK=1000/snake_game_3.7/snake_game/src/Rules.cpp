#include "Rules.h"
#include <algorithm>

bool Rules::check_collision(const Position& head_position, int32_t map_width, int32_t map_height) const {
    // Check if head position is outside the map boundaries
    if (head_position.x < 0 || head_position.x >= map_width ||
        head_position.y < 0 || head_position.y >= map_height) {
        return true;
    }
    
    return false;
}

bool Rules::check_food_consumption(const Position& food_position, const Position& snake_head_position) const {
    // Check if snake head is at the same position as food
    return (food_position.x == snake_head_position.x && 
            food_position.y == snake_head_position.y);
}

GameState Rules::update_game_state(GameState current_state, bool has_collided, bool has_eaten_food) const {
    // If snake has collided, game is over
    if (has_collided) {
        return GameState::GAME_OVER;
    }
    
    // If snake has eaten food, continue playing
    if (has_eaten_food) {
        return GameState::PLAYING;
    }
    
    // Otherwise, continue playing
    return GameState::PLAYING;
}