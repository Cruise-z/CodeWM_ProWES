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

// Structure to represent a coordinate point
struct Point {
    std::int32_t x;
    std::int32_t y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(std::int32_t x, std::int32_t y) : x(x), y(y) {}
    
    // Equality operator
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor initializes snake with initial position
    explicit Snake(const Point& initial_position = Point(0, 0));
    
    // Destructor
    ~Snake() = default;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get current head position of the snake
    Point getHeadPosition() const;
    
    // Get the full body of the snake
    const std::vector<Point>& getBody() const;
    
    // Check if the snake has collided with itself
    bool checkSelfCollision() const;

private:
    // Vector to store the snake body segments
    std::vector<Point> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H