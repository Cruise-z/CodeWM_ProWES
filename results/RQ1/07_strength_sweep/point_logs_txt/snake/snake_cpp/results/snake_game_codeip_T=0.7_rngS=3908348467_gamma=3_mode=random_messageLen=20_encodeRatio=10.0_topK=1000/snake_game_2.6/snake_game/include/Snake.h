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
    int32_t x;
    int32_t y;
};

class Snake {
public:
    // Constructor initializes the snake at position (0, 0) with length 1
    Snake();
    
    // Destructor
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    // Move the snake in the specified direction
    void move(Direction dir);
    
    // Grow the snake by one unit
    void grow();
    
    // Get the current position of the snake's head
    Position get_position() const;
    
    // Get the current length of the snake
    uint32_t get_length() const;
    
    // Check if the snake has collided with itself
    bool check_self_collision() const;

private:
    // Vector to store all segments of the snake
    std::vector<Position> segments_;
    
    // Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H