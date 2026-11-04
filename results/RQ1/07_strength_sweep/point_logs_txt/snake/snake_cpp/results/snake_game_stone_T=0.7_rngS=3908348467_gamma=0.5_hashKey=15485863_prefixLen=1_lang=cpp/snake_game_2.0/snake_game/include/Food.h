#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
private:
    Position position_;

public:
    Food();
    ~Food() = default;
    
    // Generation methods
    void Generate();
    
    // Accessor methods
    Position GetPosition() const;
    
    // Utility methods
    void SetPosition(const Position& pos);
};

#endif // FOOD_H