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
    explicit Snake(const Position& initial_position = {0, 0});
    ~Snake() = default;
    
    void Move(Direction direction);
    void Grow();
    Position GetPosition() const;
    std::vector<Position> GetBody() const;
    bool IsCollidingWithSelf() const;

private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H