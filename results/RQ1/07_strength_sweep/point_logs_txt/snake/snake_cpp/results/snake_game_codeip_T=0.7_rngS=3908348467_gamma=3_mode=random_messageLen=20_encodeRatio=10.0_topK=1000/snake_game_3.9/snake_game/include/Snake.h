#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum to represent direction of snake movement
enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

// Structure to represent a position on the game grid
struct Position {
    int16_t x;
    int16_t y;
};

class Snake {
public:
    // Constructor initializes the snake at position (0, 0) with length 1
    Snake();
    
    // Delete copy constructor and assignment operator to prevent copying
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction dir);
    
    // Grow the snake by one segment
    void grow();
    
    // Get current position of the snake's head
    Position get_position() const;
    
    // Set position of the snake's head
    void set_position(Position pos);
    
    // Get the current length of the snake
    uint16_t get_length() const;
    
    // Check if the snake has collided with itself
    bool has_collided_with_self() const;
    
private:
    // Vector to store all positions of the snake segments
    std::vector<Position> segments_;
    
    // Current direction of movement
    Direction direction_;
    
    // Previous direction of movement (to prevent 180-degree turns)
    Direction previous_direction_;
};

#endif // SNAKE_H