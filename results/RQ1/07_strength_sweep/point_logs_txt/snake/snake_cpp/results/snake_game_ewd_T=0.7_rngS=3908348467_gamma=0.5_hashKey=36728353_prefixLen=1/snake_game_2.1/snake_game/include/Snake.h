#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum to represent the direction of snake movement
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

// Structure to represent a coordinate position
struct Position {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Position() : x(0), y(0) {}
    
    // Parameterized constructor
    Position(std::int32_t x, std::int32_t y) : x(x), y(y) {}
    
    // Equality operator for comparing positions
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor initializes the snake with a starting position
    explicit Snake(const Position& start_position = Position(0, 0));
    
    // Destructor
    ~Snake() = default;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current head position of the snake
    Position getHeadPosition() const;
    
    // Get all segments of the snake
    const std::vector<Position>& getSegments() const;
    
    // Check if the snake has collided with itself
    bool checkSelfCollision() const;

private:
    // Vector to store all segments of the snake
    std::vector<Position> segments_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H