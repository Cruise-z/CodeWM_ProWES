#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    // Check if the snake has collided with itself
    static bool check_self_collision(const Snake& snake, const Map& map);
    
    // Check if the snake has collided with the wall
    static bool check_wall_collision(const Snake& snake, const Map& map);
    
    // Check if the snake has consumed food
    static bool check_food_consumption(const Snake& snake, const Food& food);
    
    // Update the game state based on current conditions
    static void update_game_state(Snake& snake, Food& food, const Map& map, bool& is_game_over);

private:
    // Private constructor to prevent instantiation
    Rules();
};

#endif // RULES_H