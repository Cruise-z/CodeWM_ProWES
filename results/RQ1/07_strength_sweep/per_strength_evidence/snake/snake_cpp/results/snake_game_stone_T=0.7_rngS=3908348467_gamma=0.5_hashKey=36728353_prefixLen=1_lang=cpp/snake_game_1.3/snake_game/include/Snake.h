#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Forward declaration to avoid circular dependency
class Map;

enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

class Snake {
public:
    // Constructor initializes snake with default position
    Snake();
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get the current position of the snake's head
    std::pair<int, int> getPosition() const;
    
    // Set the position of the snake's head
    void setPosition(std::pair<int, int> position);
    
    // Get the full body of the snake
    const std::vector<std::pair<int, int>>& getBody() const;
    
    // Check if the snake collides with itself
    bool collidesWithSelf() const;
    
    // Check if the snake is at the given position
    bool isAtPosition(std::pair<int, int> position) const;

private:
    // Snake body segments stored as (row, column) coordinates
    std::vector<std::pair<int, int>> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H