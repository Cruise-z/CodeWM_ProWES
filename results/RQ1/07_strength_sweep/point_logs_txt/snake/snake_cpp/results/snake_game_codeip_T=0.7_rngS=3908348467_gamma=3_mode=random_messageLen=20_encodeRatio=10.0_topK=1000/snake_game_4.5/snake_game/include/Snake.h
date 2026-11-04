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
    explicit Snake();
    ~Snake() = default;
    
    void move(Direction dir);
    void grow();
    Position get_position() const;
    void set_position(const Position& pos);
    int get_length() const;

private:
    std::vector<Position> body_;
    Direction direction_;
    Position head_;
};

#endif // SNAKE_H