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
     * @param dir Direction to move
     */
    void move(Direction dir);
    
    /**
     * Grows the snake by adding a new segment at the tail
     */
    void grow();
    
    /**
     * Gets the current position of the snake's head
     * @return Head position
     */
    Position getHeadPosition() const;
    
    /**
     * Sets the initial position of the snake
     * @param pos Initial position
     */
    void setPosition(const Position& pos);
    
    /**
     * Checks if the snake collides with itself
     * @return True if collision occurs, false otherwise
     */
    bool collidesWithSelf() const;
    
    /**
     * Gets the current length of the snake
     * @return Length of snake
     */
    size_t getLength() const;
    
    /**
     * Clears the snake body
     */
    void clear();
    
private:
    std::vector<Position> body_;
    Direction current_direction_;
};

#endif // SNAKE_H