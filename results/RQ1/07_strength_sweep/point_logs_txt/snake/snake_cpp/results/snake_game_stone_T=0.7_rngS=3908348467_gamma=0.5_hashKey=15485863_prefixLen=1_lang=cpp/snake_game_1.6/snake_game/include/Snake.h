#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"  // Include Map for Position definition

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
    explicit Snake(const Position& initial_position = {0, 0});
    ~Snake() = default;

    void Move(Direction direction);
    void Grow();
    Position GetPosition() const;
    void SetPosition(const Position& position);
    std::vector<Position> GetBody() const;

private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H