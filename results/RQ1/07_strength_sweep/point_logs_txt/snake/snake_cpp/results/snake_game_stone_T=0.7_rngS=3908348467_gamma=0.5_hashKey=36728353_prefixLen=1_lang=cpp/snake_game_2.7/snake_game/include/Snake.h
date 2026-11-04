#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum to represent the direction of snake movement
enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

// Structure to represent a 2D point
struct Point {
    int16_t x;
    int16_t y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(int16_t x, int16_t y) : x(x), y(y) {}
};

class Snake {
public:
    // Constructor
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Get the current position of the snake's head
    Point getPosition() const;
    
    // Set the position of the snake's head
    void setPosition(const Point& position);
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current length of the snake
    size_t getLength() const;
    
    // Check if the snake collides with itself
    bool collidesWithSelf() const;

private:
    // Vector to store the snake segments (head is at index 0)
    std::vector<Point> segments_;
    
    // Current direction of the snake movement
    Direction current_direction_;
};

#endif // SNAKE_H