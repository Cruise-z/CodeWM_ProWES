#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

/**
 * @brief Direction enum for snake movement
 */
enum class Direction : std::uint8_t {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Position struct to represent coordinates
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Constructor for Position
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int x = 0, int y = 0) : x(x), y(y) {}
};

/**
 * @brief Snake entity class
 * 
 * This class represents the snake in the game, handling its movement,
 * growth, and position tracking.
 */
class Snake {
public:
    /**
     * @brief Construct a new Snake object
     * 
     * Initializes the snake with a default length of 1 at position (0,0)
     */
    Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * Updates the snake's position based on the given direction.
     * The snake grows when it consumes food.
     * 
     * @param direction Direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grow the snake by one segment
     * 
     * Adds a new segment to the end of the snake.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return Position of the snake's head
     */
    Position getHeadPosition() const;

    /**
     * @brief Get the current length of the snake
     * 
     * @return Length of the snake
     */
    std::size_t getLength() const;

    /**
     * @brief Set the position of the snake's head
     * 
     * @param position New head position
     */
    void setPosition(const Position& position);

private:
    /// Vector to store the positions of all segments of the snake
    std::vector<Position> body_;
    
    /// Current direction of the snake movement
    Direction direction_;
};

#endif // SNAKE_H