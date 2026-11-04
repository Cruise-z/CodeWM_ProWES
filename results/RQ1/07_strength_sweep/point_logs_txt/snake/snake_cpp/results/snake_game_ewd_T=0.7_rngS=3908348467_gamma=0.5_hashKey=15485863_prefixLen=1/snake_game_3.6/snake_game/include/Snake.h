#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

/**
 * @brief Direction enumeration for snake movement
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Position structure to represent coordinates
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Default constructor
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates
     * @param x_coord X coordinate
     * @param y_coord Y coordinate
     */
    Position(int x_coord, int y_coord) : x(x_coord), y(y_coord) {}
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
     */
    Snake();

    /**
     * @brief Get the current position of the snake's head
     * @return Position of the snake's head
     */
    Position getPosition() const;

    /**
     * @brief Set the position of the snake's head
     * @param pos New position for the snake's head
     */
    void setPosition(const Position& pos);

    /**
     * @brief Move the snake in the specified direction
     * @param direction Direction to move the snake
     */
    void move(Direction direction);

    /**
     * @brief Grow the snake by adding a segment at the tail
     */
    void grow();

    /**
     * @brief Get the length of the snake
     * @return Current length of the snake
     */
    size_t getLength() const;

private:
    Position head_;        ///< Current position of the snake's head
    std::vector<Position> body_;  ///< Vector storing the positions of the snake's body segments
    Direction current_direction_; ///< Current movement direction of the snake
};

#endif // SNAKE_H