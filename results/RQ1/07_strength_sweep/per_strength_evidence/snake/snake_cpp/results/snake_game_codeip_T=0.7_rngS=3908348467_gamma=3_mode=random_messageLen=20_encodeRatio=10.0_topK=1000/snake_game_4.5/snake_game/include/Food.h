#ifndef FOOD_H
#define FOOD_H

#include "Map.h"

class Food {
public:
    explicit Food();
    ~Food() = default;
    
    Position generate();
    bool consume();
    Position get_position() const;
    void set_position(const Position& pos);

private:
    Position position_;
    bool is_active_;
};

#endif // FOOD_H