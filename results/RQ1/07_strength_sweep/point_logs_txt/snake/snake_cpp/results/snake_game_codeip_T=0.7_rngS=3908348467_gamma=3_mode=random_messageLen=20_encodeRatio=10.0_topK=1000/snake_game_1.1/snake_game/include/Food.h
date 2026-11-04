#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    explicit Food(const Map& map);
    ~Food() = default;
    
    void generate(const Map& map);
    Position get_position() const;
    void set_position(const Position& position);

private:
    Position position_;
};

#endif // FOOD_H