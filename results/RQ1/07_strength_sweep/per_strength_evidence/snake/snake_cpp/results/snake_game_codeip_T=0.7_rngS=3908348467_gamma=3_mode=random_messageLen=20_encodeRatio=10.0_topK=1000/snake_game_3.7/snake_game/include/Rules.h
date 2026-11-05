#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

// Enum to represent the game state
enum class GameState : uint8_t {
    PLAYING,
    GAME_OVER
};

class Rules {
public:
    // Default constructor
    Rules() = default;
    
    // Default destructor
    ~Rules() = default;
    
    // Check if the snake has collided with the walls or itself
    bool check_collision(const Position& head_position, int32_t map_width, int32_t map_height) const;
    
    // Check if the snake has consumed the food
    bool check_food_consumption(const Position& food_position, const Position& snake_head_position) const;
    
    // Update the game state based on current conditions
    GameState update_game_state(GameState current_state, bool has_collided, bool has_eaten_food) const;

private:
    // Helper method to check if snake collides with itself
    bool has_collided_with_self(const Snake& snake) const;
};

#endif // RULES_H