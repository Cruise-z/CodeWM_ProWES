#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    Food();
    ~Food() = default;

    void Generate(const Position& position);
    Position GetPosition() const;
    bool IsConsumed() const;
    void Consume();

private:
    Position position_;
    bool consumed_;
};

#endif // FOOD_H