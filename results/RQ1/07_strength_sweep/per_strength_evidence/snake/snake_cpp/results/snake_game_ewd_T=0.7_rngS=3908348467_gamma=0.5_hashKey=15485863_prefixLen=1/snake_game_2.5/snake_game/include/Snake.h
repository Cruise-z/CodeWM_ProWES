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
    
    // Equality operator
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor initializes snake with a starting position
    explicit Snake(const Point& start_position = Point(0, 0));
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction dir);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current head position of the snake
    Point getHeadPosition() const;
    
    // Get the length of the snake
    std::size_t getLength() const;
    
    // Set the position of the snake's head
    void setPosition(const Point& pos);
    
    // Get all segments of the snake
    const std::vector<Point>& getSegments() const;

private:
    // Vector to store all segments of the snake
    std::vector<Point> segments_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H