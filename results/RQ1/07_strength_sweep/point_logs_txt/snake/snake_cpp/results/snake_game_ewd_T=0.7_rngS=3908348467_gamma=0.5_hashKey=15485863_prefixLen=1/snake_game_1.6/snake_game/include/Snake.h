#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum to represent direction of snake movement
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

// Structure to represent a coordinate on the game map
struct Point {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(std::int32_t x_, std::int32_t y_) : x(x_), y(y_) {}
};

class Snake {
public:
    // Constructor initializes snake with initial position
    explicit Snake(const Point& initial_position);
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void Move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void Grow();
    
    // Get current head position of the snake
    const Point& GetHeadPosition() const;
    
    // Get the length of the snake
    std::size_t GetLength() const;
    
    // Set the position of the snake's head
    void SetPosition(const Point& position);

private:
    // Vector to store all segments of the snake
    std::vector<Point> segments_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H