#ifndef FOOD_H
#define FOOD_H

#include "Map.h"
#include "Snake.h"

class Food {
public:
    Food();
    ~Food();
    
    void generate(int map_width, int map_height);
    void consume();
    Position getPosition() const;
    bool isConsumed() const;
    void setPosition(const Position& pos);

private:
    Position position_;
    bool consumed_;
};

#endif // FOOD_H