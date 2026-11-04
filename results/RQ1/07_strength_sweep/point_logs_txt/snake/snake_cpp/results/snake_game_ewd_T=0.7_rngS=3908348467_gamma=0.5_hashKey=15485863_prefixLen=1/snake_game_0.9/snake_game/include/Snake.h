#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

// Forward declaration to avoid circular dependencies
class Map;

class Snake {
private:
    std::vector<std::pair<int, int>> body;  // Each segment represented as (x, y) coordinates
    std::pair<int, int> direction;         // Direction vector (dx, dy)
    bool growing;                          // Flag to indicate if snake should grow next move

public:
    // Constructor initializes snake at center of map
    explicit Snake(const Map& map);
    
    // Destructor
    ~Snake() = default;
    
    // Move the snake in its current direction
    void move();
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Change the direction of the snake
    void changeDirection(std::pair<int, int> newDirection);
    
    // Get the head position of the snake
    std::pair<int, int> getHead() const;
    
    // Get the entire body of the snake
    const std::vector<std::pair<int, int>>& getBody() const;
    
    // Check if snake collides with itself
    bool collidesWithSelf() const;
    
    // Check if snake is at a given position
    bool isAtPosition(int x, int y) const;
    
    // Reset snake to initial state
    void reset(const Map& map);
};

#endif // SNAKE_H