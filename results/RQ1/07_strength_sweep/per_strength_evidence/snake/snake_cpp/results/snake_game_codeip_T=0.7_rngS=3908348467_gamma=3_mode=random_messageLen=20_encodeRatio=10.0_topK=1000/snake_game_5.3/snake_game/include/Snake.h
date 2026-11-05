#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

// Enum to represent direction of snake movement
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

// Structure to represent a position on the map
struct Position {
    int x;
    int y;
};

class Snake {
public:
    // Constructor initializes the snake at the center of the map
    explicit Snake(const Map& map);
    
    // Move the snake in the specified direction
    void move(Direction dir);
    
    // Grow the snake by one unit
    void grow();
    
    // Get current position of the snake's head
    Position get_position() const;
    
    // Get the length of the snake
    size_t get_length() const;
    
    // Check if the snake has collided with itself
    bool check_self_collision() const;
    
private:
    // Current position of the snake's head
    Position head_;
    
    // List of all positions occupied by the snake
    std::vector<Position> body_;
    
    // Direction the snake is currently moving
    Direction direction_;
    
    // Reference to the game map to check boundaries
    const Map& map_;
};

#endif // SNAKE_H