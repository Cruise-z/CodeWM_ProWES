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
};

class Snake {
public:
    Snake();
    ~Snake() = default;
    
    void Move(Direction direction);
    void Grow();
    Position GetHead() const;
    void SetHead(Position pos);
    std::vector<Position> GetBody() const;
    bool IsSelfColliding() const;

private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H