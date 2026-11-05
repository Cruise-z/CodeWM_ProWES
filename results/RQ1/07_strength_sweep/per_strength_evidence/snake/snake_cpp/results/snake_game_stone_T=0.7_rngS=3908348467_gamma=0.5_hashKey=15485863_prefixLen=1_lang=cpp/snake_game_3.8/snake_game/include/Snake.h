#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Enum to represent directions the snake can move
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

// Structure to represent a position on the game grid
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
    // Constructor initializes snake with default position
    Snake();
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get current position of the snake's head
    Position getPosition() const;
    
    // Set position of the snake's head
    void setPosition(const Position& pos);
    
    // Get all positions of the snake body segments
    std::vector<Position> getBody() const;
    
    // Check if snake has collided with itself
    bool checkSelfCollision() const;
    
    // Get current length of the snake
    size_t getLength() const;

private:
    // Vector to store positions of all snake segments
    std::vector<Position> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H