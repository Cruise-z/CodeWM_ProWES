#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    Food();
    ~Food() = default;
    
    Position Generate();
    bool Consume(const Position& position);

private:
    Position current_position_;
};

#endif // FOOD_H