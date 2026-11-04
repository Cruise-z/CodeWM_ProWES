#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    Food();
    ~Food() = default;
    
    Position get_position() const;
    void generate(const Map& map);

private:
    Position position_;
};

#endif // FOOD_H