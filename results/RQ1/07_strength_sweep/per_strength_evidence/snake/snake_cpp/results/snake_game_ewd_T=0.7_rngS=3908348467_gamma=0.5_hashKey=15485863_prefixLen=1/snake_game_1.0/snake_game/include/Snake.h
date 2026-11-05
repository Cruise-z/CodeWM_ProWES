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
private:
    std::vector<Position> body_;
    Direction direction_;
    static constexpr int INITIAL_LENGTH = 3;
    static constexpr Position INITIAL_POSITION = {5, 5};

public:
    Snake();
    ~Snake() = default;
    
    void Move();
    void Grow();
    void ChangeDirection(Direction new_direction);
    const std::vector<Position>& GetBody() const;
    Position GetHead() const;
    Direction GetDirection() const;
    bool CheckCollision(const Position& position) const;
    bool CheckSelfCollision() const;
};

#endif // SNAKE_H