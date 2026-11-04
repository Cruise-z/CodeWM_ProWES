#ifndef RULES_H
#define RULES_H

#include "Snake.h"
#include "Food.h"
#include "Map.h"

class Rules {
public:
    Rules();
    ~Rules() = default;
    
    bool check_collision(const Snake& snake, const Map& map) const;
    bool check_food_consumption(const Snake& snake, const Food& food) const;
    void update_game_state(Snake& snake, Food& food, const Map& map);

private:
    static constexpr int DEFAULT_MAP_WIDTH = 20;
    static constexpr int DEFAULT_MAP_HEIGHT = 20;
};

#endif // RULES_H