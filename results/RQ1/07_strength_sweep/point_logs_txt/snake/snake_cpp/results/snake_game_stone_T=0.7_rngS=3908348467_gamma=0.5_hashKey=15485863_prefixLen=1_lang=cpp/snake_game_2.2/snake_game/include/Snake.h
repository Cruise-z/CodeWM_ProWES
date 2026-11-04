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
public:
    // Constructor with optional initial position and direction
    explicit Snake(Position initial_pos = Position(0, 0), Direction initial_dir = Direction::RIGHT);
    
    // Destructor
    ~Snake() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in its current direction
    void Move();
    
    // Change the direction of the snake
    void ChangeDirection(Direction new_direction);
    
    // Grow the snake by adding a segment at the tail
    void Grow();
    
    // Get the current position of the snake's head
    Position GetPosition() const;
    
    // Get the full body positions of the snake
    std::vector<Position> GetBody() const;
    
    // Set the position of the snake's head
    void SetPosition(const Position& pos);
    
    // Get the current direction of the snake
    Direction GetDirection() const;

private:
    std::vector<Position> body_;  // The snake's body segments
    Direction direction_;         // Current direction of movement
    
    // Helper function to calculate next position based on current position and direction
    Position CalculateNextPosition(const Position& current_pos, Direction dir) const;
};

#endif // SNAKE_H