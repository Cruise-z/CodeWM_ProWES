#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Forward declaration to avoid including Direction header
enum class Direction : int8_t;

struct Position {
    int16_t x;
    int16_t y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    explicit Snake();
    ~Snake() = default;
    
    // Deleted copy constructor and assignment operator
    Snake(const Snake&) = delete;
    Snake& operator=(const Snake&) = delete;
    
    /**
     * Moves the snake in the specified direction
     * @param direction The direction to move the snake
     */
    void move(Direction direction);
    
    /**
     * Grows the snake by adding a new segment at the tail
     */
    void grow();
    
    /**
     * Gets the current position of the snake's head
     * @return The head position
     */
    Position getPosition() const;
    
    /**
     * Sets the position of the snake's head
     * @param position The new head position
     */
    void setPosition(const Position& position);
    
    /**
     * Gets the current length of the snake
     * @return The snake length
     */
    uint16_t getLength() const;
    
    /**
     * Checks if the snake collides with itself
     * @return True if collision detected, false otherwise
     */
    bool checkSelfCollision() const;
    
private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H