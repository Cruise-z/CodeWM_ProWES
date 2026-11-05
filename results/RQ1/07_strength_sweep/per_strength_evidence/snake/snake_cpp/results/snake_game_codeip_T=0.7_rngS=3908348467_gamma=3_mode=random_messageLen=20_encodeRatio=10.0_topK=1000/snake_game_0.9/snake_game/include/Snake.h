#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Forward declaration to avoid circular dependencies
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
    Position direction_;

public:
    explicit Snake();
    ~Snake() = default;
    
    // Get current snake length
    size_t getLength() const;
    
    // Get current snake head position
    Position getHeadPosition() const;
    
    // Move snake in current direction
    void move();
    
    // Move snake to specific position
    void move(const Position& new_position);
    
    // Grow snake by adding a segment at the tail
    void grow();
    
    // Set snake direction
    void setDirection(const Position& direction);
    
    // Get current snake direction
    Position getDirection() const;
    
    // Check if snake collides with itself
    bool checkSelfCollision() const;
    
    // Clear snake body
    void clear();
};

#endif // SNAKE_H