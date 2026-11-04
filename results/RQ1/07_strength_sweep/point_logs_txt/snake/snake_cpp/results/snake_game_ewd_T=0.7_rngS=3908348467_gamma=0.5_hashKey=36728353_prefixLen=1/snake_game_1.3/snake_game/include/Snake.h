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
    // Constructor initializes snake with a starting position
    explicit Snake(std::pair<int, int> initial_position);
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a segment at the tail
    void grow();
    
    // Get current position of the snake's head
    std::pair<int, int> getPosition() const;
    
    // Set the position of the snake's head
    void setPosition(std::pair<int, int> position);
    
    // Get the full body of the snake
    const std::vector<std::pair<int, int>>& getBody() const;
    
    // Check if the snake has collided with itself
    bool collidesWithSelf() const;
    
    // Check if the snake has collided with the map boundaries
    bool collidesWithBoundary(const Map& map) const;

private:
    // The body of the snake, where the first element is the head
    std::vector<std::pair<int, int>> body_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H