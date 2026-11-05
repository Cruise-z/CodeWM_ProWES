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
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(int x, int y) : x(x), y(y) {}
};

class Snake {
private:
    std::vector<Position> body_;
    Direction direction_;
    static const int INITIAL_LENGTH = 3;

public:
    Snake();
    ~Snake() = default;
    
    // Movement methods
    void Move();
    void ChangeDirection(Direction new_direction);
    
    // Growth methods
    void Grow();
    
    // Accessor methods
    Position GetHeadPosition() const;
    std::vector<Position> GetBody() const;
    Direction GetDirection() const;
    
    // Utility methods
    void SetPosition(const Position& pos);
    Position GetPosition() const;
};

#endif // SNAKE_H