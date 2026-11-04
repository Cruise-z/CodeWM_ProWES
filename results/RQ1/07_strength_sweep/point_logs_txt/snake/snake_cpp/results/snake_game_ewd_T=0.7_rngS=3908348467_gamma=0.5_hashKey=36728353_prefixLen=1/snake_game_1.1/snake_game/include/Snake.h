#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Enum to represent direction of snake movement
enum class Direction {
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
    
    // Equality operator for comparing points
    bool operator==(const Point& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    // Constructor initializes snake with a starting position
    explicit Snake(const Point& start_position = Point(0, 0));
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current position of the snake's head
    Point getHeadPosition() const;
    
    // Get the entire body of the snake
    const std::vector<Point>& getBody() const;
    
    // Set the position of the snake's head
    void setPosition(const Point& position);

private:
    // The body of the snake represented as a vector of points
    std::vector<Point> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H