#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Forward declaration to avoid circular dependency
class Map;

// Enum for snake direction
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
    Position(std::int32_t x_val, std::int32_t y_val) : x(x_val), y(y_val) {}
    
    // Equality operator for comparing positions
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor initializes snake with default position and direction
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in its current direction
    void move();
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get the current position of the snake's head
    Position getHeadPosition() const;
    
    // Get the current direction of the snake
    Direction getDirection() const;
    
    // Set the direction of the snake (with validation to prevent 180-degree turns)
    void setDirection(Direction direction);
    
    // Get the current length of the snake
    std::size_t getLength() const;
    
    // Set the initial position of the snake
    void setPosition(const Position& position);
    
    // Check if the snake has collided with itself
    bool checkSelfCollision() const;
    
    // Check if the snake has collided with the wall
    bool checkWallCollision(const Map& map) const;

private:
    // Vector to store all segments of the snake
    std::vector<Position> segments_;
    
    // Current direction of the snake
    Direction direction_;
    
    // Maximum length of the snake (used for collision detection)
    static constexpr std::size_t MAX_LENGTH = 1000;
};

#endif // SNAKE_H