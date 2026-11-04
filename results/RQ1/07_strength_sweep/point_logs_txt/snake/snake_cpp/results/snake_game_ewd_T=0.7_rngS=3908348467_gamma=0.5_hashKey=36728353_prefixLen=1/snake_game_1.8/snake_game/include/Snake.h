#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"  // Include Map for Position definition

/**
 * @brief Represents the direction of snake movement.
 */
enum class Direction {
    UP,
    DOWN,
    LEFT,
    RIGHT
};

/**
 * @brief Represents a position on the game map.
 */
struct Position {
    int x;
    int y;
    
    /**
     * @brief Default constructor initializes position to (0, 0).
     */
    Position() : x(0), y(0) {}
    
    /**
     * @brief Constructor with explicit coordinates.
     * @param x X coordinate
     * @param y Y coordinate
     */
    Position(int x, int y) : x(x), y(y) {}
};

/**
 * @brief Represents the snake entity in the game.
 * 
 * The snake consists of a head and body segments. It moves in a specified direction
 * and can grow when it consumes food.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default initial position and direction.
     */
    Snake();

    /**
     * @brief Moves the snake one step in its current direction.
     */
    void Move();

    /**
     * @brief Changes the direction of the snake.
     * @param direction New direction for the snake
     */
    void ChangeDirection(Direction direction);

    /**
     * @brief Gets the current head position of the snake.
     * @return Position of the snake's head
     */
    Position GetHeadPosition() const;

    /**
     * @brief Gets all body segment positions of the snake.
     * @return Vector of positions representing the snake's body
     */
    std::vector<Position> GetBodyPositions() const;

    /**
     * @brief Makes the snake grow by adding a new segment at the tail.
     */
    void Grow();

    /**
     * @brief Checks if the snake has collided with itself.
     * @return True if collision occurred, false otherwise
     */
    bool HasSelfCollision() const;

private:
    std::vector<Position> body_;     ///< Body segments of the snake
    Direction current_direction_;    ///< Current movement direction
    static const int INITIAL_LENGTH_ = 3;  ///< Initial length of the snake
};

#endif // SNAKE_H