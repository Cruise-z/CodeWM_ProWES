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
    
    void move(Direction direction);
    void grow();
    void setPosition(const Position& pos);
    Position getPosition() const;
    std::vector<Position> getBody() const;
    size_t getLength() const;
    
private:
    std::vector<Position> body_;
    Direction current_direction_;
    const Map& map_;
    
    void updateBody();
};

#endif // SNAKE_H