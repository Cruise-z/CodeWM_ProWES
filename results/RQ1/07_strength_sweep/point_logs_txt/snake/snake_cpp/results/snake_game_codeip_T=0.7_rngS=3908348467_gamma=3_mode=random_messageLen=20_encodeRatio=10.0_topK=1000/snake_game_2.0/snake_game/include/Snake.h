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
    // Constructor initializes the snake with a starting position and length
    explicit Snake(const Position& head_position, int initial_length = 1);
    
    // Move the snake in the specified direction
    void move(Direction dir);
    
    // Grow the snake by one segment
    void grow();
    
    // Get the current length of the snake
    int getLength() const;
    
    // Get the position of the snake's head
    Position getHeadPosition() const;
    
    // Get all positions occupied by the snake
    const std::vector<Position>& getBody() const;
    
    // Check if the snake collides with itself
    bool collidesWithSelf() const;

private:
    // Vector to store all positions occupied by the snake
    std::vector<Position> body_;
    
    // Current direction of movement
    Direction direction_;
    
    // Helper function to calculate new head position based on direction
    Position calculateNewHeadPosition(const Position& current_head, Direction dir) const;
};

#endif // SNAKE_H