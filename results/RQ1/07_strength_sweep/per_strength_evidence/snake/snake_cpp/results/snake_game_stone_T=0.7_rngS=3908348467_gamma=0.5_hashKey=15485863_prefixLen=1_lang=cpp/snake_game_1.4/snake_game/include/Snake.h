#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"  // Include Map for Position and Bounds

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

    // Delete copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;

    void Move(Direction direction);
    void Grow();
    Position GetPosition() const;
    void SetPosition(Position pos);
    std::vector<Position> GetBody() const;

private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H