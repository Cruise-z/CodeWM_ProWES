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
    explicit Snake(int initial_length = 3);
    ~Snake() = default;
    
    void move(Direction dir);
    void grow();
    void setDirection(Direction dir);
    Direction getDirection() const;
    Position getPosition() const;
    std::vector<Position> getBody() const;
    void setPosition(const Position& pos);
    bool checkCollision(const Map& map) const;
    bool checkSelfCollision() const;

private:
    std::vector<Position> body_;
    Direction direction_;
    int initial_length_;
};

#endif // SNAKE_H