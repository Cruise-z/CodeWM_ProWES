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
    explicit Snake(const Map& map);
    ~Snake() = default;
    
    void Move(Direction direction);
    void Grow();
    Position GetHeadPosition() const;
    std::vector<Position> GetBody() const;
    bool IsCollidingWithSelf() const;
    bool IsOutOfBounds(const Map& map) const;

private:
    std::vector<Position> body_;
    Direction current_direction_;
    static constexpr int kInitialLength = 3;
    static constexpr int kInitialX = 5;
    static constexpr int kInitialY = 5;
};

#endif // SNAKE_H