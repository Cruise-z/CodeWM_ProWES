#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules() = default;
    ~Rules() = default;
    
    bool check_collision(const Snake& snake, const Map& map) const;
    bool check_food_consumption(const Snake& snake, const Food& food) const;
    void update_game_state(Snake& snake, Food& food, const Map& map);

private:
    bool is_snake_outside_map(const Snake& snake, const Map& map) const;
    bool is_snake_colliding_with_self(const Snake& snake) const;
};

#endif // RULES_H