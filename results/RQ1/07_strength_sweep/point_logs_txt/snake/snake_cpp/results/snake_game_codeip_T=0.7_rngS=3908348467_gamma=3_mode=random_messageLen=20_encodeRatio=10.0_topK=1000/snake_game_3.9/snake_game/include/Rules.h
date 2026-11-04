#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"
#include <cstdint>

class Rules {
public:
    // Constructor
    Rules();
    
    // Delete copy constructor and assignment operator to prevent copying
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if snake has collided with walls or itself
    bool check_collision(const Position& head_position, const Map& map) const;
    
    // Check if snake has consumed food
    bool check_food_consumption(const Position& snake_head, const Food& food) const;
    
    // Update game state based on current conditions
    void update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // Maximum allowed length for the snake before game ends
    static constexpr uint16_t MAX_SNAKE_LENGTH = 100;
};

#endif // RULES_H