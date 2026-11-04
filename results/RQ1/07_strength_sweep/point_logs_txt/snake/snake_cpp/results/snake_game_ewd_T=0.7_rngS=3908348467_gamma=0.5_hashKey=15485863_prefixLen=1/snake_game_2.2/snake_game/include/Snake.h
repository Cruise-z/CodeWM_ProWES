#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <cstdint>

/**
 * @brief Direction enum for snake movement
 */
enum class Direction : std::int8_t {
    UP = 0,
    DOWN = 1,
    LEFT = 2,
    RIGHT = 3
};

/**
 * @brief Position structure for snake segments
 */
struct Position {
    std::int32_t x;
    std::int32_t y;
    
    /**
     * @brief Default constructor
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with coordinates
     * @param x_coord X coordinate
     * @param y_coord Y coordinate
     */
    Position(std::int32_t x_coord, std::int32_t y_coord) : x(x_coord), y(y_coord) {}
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
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Move the snake in the specified direction
     * 
     * Updates the snake's position by moving one segment in the given direction.
     * 
     * @param direction The direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grow the snake by adding a new segment
     * 
     * Increases the snake's length by adding a new segment at the tail.
     */
    void grow();

    /**
     * @brief Get the current position of the snake's head
     * 
     * @return Position of the snake's head
     */
    const Position& getHeadPosition() const;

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

    /**
     * @brief Get all positions of the snake segments
     * 
     * @return Vector containing all snake segment positions
     */
    const std::vector<Position>& getPositions() const;

private:
    /// Snake body segments
    std::vector<Position> positions_;
    
    /// Current direction of movement
    Direction current_direction_;
};

#endif // SNAKE_H