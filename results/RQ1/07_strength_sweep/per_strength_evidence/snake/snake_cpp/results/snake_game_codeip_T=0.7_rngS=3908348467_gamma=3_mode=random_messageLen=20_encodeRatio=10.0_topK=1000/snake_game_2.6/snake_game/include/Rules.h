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
    
    // Destructor
    ~Rules() = default;
    
    // Deleted copy constructor and assignment operator
    Rules(const Rules&) = delete;
    Rules& operator=(const Rules&) = delete;
    
    // Check if the snake has collided with the walls or itself
    bool check_collision(const Position& head_position, const Map& map) const;
    
    // Check if the snake has consumed the food
    bool check_food_consumption(const Position& snake_head, const Food& food) const;
    
    // Update the game state based on current conditions
    void update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // Helper function to check if snake collides with itself
    bool check_self_collision(const Snake& snake) const;
};

#endif // RULES_H