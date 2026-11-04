#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

// Forward declaration to avoid circular dependency
struct Position;

class Snake {
public:
    explicit Snake(const Map& map);
    ~Snake() = default;
    
    // Move the snake in the given direction
    void move(Direction direction);
    
    // Grow the snake by one unit
    void grow();
    
    // Get the current position of the snake's head
    Position getPosition() const;
    
    // Get the current length of the snake
    size_t getLength() const;
    
    // Check if the snake is alive (not crashed)
    bool isAlive() const;
    
    // Reset the snake to its initial state
    void reset();
    
    // Set the snake's position (for testing purposes)
    void setPosition(const Position& pos);

private:
    std::vector<Position> body_;  // The snake's body segments
    Direction direction_;         // Current moving direction
    bool alive_;                  // Whether the snake is still alive
    const Map& map_;              // Reference to the game map
    
    // Helper function to calculate new head position
    Position calculateNewHeadPosition(const Position& currentHead, Direction direction) const;
    
    // Helper function to check if position is valid (within map bounds)
    bool isValidPosition(const Position& pos) const;
};

#endif // SNAKE_H