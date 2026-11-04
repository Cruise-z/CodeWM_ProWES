#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Enum for snake movement direction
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
    // Constructor initializes the snake at the center of the map
    explicit Snake();
    
    // Default destructor
    ~Snake() = default;
    
    // Move the snake in the specified direction
    void move(Direction direction);
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get the current position of the snake's head
    Position get_position() const;
    
    // Get the length of the snake
    size_t get_length() const;
    
    // Check if the snake has collided with itself
    bool has_collided_with_self() const;
    
private:
    // Vector to store all segments of the snake
    std::vector<Position> segments_;
    
    // Current direction of movement
    Direction current_direction_;
    
    // Size of each grid cell (for potential future use)
    static constexpr int32_t kGridSize = 1;
};

#endif // SNAKE_H