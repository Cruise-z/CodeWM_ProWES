#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    Food();
    ~Food() = default;

    Position Generate();
    bool Consume(const Position& position);
    Position GetPosition() const;

private:
    Position position_;
    bool consumed_;
};

#endif // FOOD_H