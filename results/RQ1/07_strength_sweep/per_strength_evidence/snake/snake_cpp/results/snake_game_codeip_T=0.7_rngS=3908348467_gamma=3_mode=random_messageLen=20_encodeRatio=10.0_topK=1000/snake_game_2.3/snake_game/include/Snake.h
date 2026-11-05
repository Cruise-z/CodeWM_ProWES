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

// Type alias for snake position
using Position = std::pair<int, int>;

// Snake class represents the snake entity in the game
class Snake {
public:
    // Constructor initializes the snake at the starting position
    Snake();
    
    // Move the snake in the specified direction
    void move(Direction dir);
    
    // Grow the snake by adding a new segment at the tail
    void grow();
    
    // Get the current positions of all segments of the snake
    const std::vector<Position>& get_position() const;
    
    // Check if the snake has collided with itself
    bool is_self_collision() const;
    
    // Reset the snake to its initial state
    void reset();

private:
    // Vector to store positions of all snake segments
    std::vector<Position> body_;
    
    // Current direction of movement
    Direction direction_;
    
    // Initial size of the snake
    static constexpr int INITIAL_SIZE = 1;
    
    // Initial position of the snake
    static constexpr Position INITIAL_POSITION = {0, 0};
};

#endif // SNAKE_H