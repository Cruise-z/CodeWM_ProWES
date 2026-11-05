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

// Structure to represent a position on the game grid
struct Position {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(std::int32_t x_, std::int32_t y_) : x(x_), y(y_) {}
    
    // Equality operator for comparing positions
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor initializes the snake with a default position
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Delete copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current position of the snake's head
    Position getPosition() const;
    
    // Get all positions of the snake segments
    const std::vector<Position>& getSegments() const;
    
    // Reset the snake to its initial state
    void reset();

private:
    // Vector to store all positions of the snake segments
    std::vector<Position> segments_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H