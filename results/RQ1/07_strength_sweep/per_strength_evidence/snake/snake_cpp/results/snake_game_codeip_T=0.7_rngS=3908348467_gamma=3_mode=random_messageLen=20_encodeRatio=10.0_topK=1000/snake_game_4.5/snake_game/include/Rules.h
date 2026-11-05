#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    bool check_collision(const Position& head, const Map& map) const;
    bool check_food_consumption(const Position& snake_head, const Position& food_pos) const;
    void update_game_state(Snake& snake, Food& food, const Map& map);

private:
    // No private members needed for current implementation
};

#endif // RULES_H