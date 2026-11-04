#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Forward declaration to avoid circular dependencies
struct Point {
    int x;
    int y;
    
    Point(int x = 0, int y = 0) : x(x), y(y) {}
};

class Snake {
private:
    std::vector<Point> body;
    Point direction;

public:
    Snake();
    ~Snake() = default;
    
    // Move the snake in its current direction
    void move();
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get the head position of the snake
    Point getHead() const;
    
    // Get the current body segments
    const std::vector<Point>& getBody() const;
    
    // Set the direction of the snake
    void setDirection(const Point& newDirection);
    
    // Get the current direction of the snake
    Point getDirection() const;
    
    // Check if snake has collided with itself
    bool checkSelfCollision() const;
};

#endif // SNAKE_H