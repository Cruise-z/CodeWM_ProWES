#ifndef SNAKE_H
#define SNAKE_H

#include <vector>

// Forward declaration to avoid circular dependencies
struct Position {
    int x;
    int y;
    
    Position(int x = 0, int y = 0) : x(x), y(y) {}
};

class Snake {
public:
    explicit Snake();
    ~Snake() = default;
    
    // Move the snake in the given direction
    void move(int dx, int dy);
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get current position of the snake's head
    Position getHeadPosition() const;
    
    // Get the length of the snake
    size_t getLength() const;
    
    // Set the initial position of the snake
    void setPosition(int x, int y);

private:
    std::vector<Position> body_;  // Snake body segments
    Position direction_;          // Movement direction (dx, dy)
};

#endif // SNAKE_H