#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum to represent the direction of the snake
enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

// Structure to represent a coordinate point
struct Point {
    int x;
    int y;
    
    // Default constructor
    Point() : x(0), y(0) {}
    
    // Parameterized constructor
    Point(int x, int y) : x(x), y(y) {}
    
    // Equality operator
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Getters
    Point getPosition() const;
    Direction getDirection() const;
    std::vector<Point> getBody() const;
    
    // Setters
    void setPosition(const Point& position);
    void setDirection(Direction direction);
    
    // Movement methods
    void move();
    void grow();
    
    // Check if the snake collides with itself
    bool collidesWithSelf() const;
    
    // Check if the snake is at a given position
    bool isAtPosition(const Point& position) const;

private:
    // Snake body segments
    std::vector<Point> body_;
    
    // Current direction of movement
    Direction direction_;
};

#endif // SNAKE_H