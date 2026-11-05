#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum to represent directions the snake can move
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

// Structure to represent a 2D coordinate
struct Position {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(std::int32_t x_, std::int32_t y_) : x(x_), y(y_) {}
};

class Snake {
public:
    // Constructor initializes the snake with a default position
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current position of the snake's head
    const Position& getPosition() const;
    
    // Get all positions of the snake body segments
    const std::vector<Position>& getBody() const;
    
    // Reset the snake to its initial state
    void reset();

private:
    // Vector to store the positions of all body segments
    std::vector<Position> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H