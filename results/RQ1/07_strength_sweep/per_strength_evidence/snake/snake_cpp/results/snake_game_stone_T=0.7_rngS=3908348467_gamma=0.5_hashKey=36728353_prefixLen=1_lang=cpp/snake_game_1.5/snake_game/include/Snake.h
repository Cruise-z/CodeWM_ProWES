#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    Snake();
    ~Snake();
    
    void move(Direction direction);
    void grow();
    void setPosition(const Position& pos);
    Position getPosition() const;
    std::vector<Position> getBody() const;
    int getLength() const;
    
private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H