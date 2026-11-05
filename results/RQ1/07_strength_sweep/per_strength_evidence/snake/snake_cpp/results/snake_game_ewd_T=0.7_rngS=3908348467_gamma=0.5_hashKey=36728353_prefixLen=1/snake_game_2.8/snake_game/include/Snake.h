#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

// Forward declaration to avoid circular dependency
class Map;

enum class Direction : uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

struct Position {
    int x;
    int y;
    
    bool operator==(const Position& other) const {
        return x == other.x && y == other.y;
    }
};

class Snake {
public:
    explicit Snake(const Map& map);
    ~Snake() = default;
    
    /**
     * Moves the snake in the specified direction
     * @param direction The direction to move
     */
    void move(Direction direction);
    
    /**
     * Makes the snake grow by adding a new segment at the tail
     */
    void grow();
    
    /**
     * Gets the current segments of the snake
     * @return Vector of positions representing snake segments
     */
    const std::vector<Position>& getSegments() const;
    
    /**
     * Sets the position of the snake's head
     * @param pos New head position
     */
    void setPosition(const Position& pos);
    
    /**
     * Checks if the snake has collided with itself
     * @return True if collision occurred, false otherwise
     */
    bool checkSelfCollision() const;

private:
    std::vector<Position> segments_;
    Direction current_direction_;
    const Map& map_;  // Reference to map for boundary checks
    
    /**
     * Calculates the next head position based on current direction
     * @param head Current head position
     * @param direction Direction to move
     * @return New head position
     */
    Position calculateNextHeadPosition(const Position& head, Direction direction) const;
};

#endif // SNAKE_H