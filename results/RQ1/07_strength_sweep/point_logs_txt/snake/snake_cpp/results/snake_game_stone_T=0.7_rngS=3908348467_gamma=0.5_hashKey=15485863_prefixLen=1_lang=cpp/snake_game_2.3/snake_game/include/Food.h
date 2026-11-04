#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    Food();
    ~Food() = default;
    
    void Generate();
    Position GetPosition() const;
    bool IsEaten() const;

private:
    Position position_;
    bool is_eaten_;
};

#endif // FOOD_H