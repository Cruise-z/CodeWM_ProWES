#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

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
 * @brief Represents a point coordinate on the game grid.
 */
using Position = std::pair<int, int>;

/**
 * @brief Represents the snake entity in the game.
 * 
 * The Snake class handles the snake's position, length, and movement logic.
 * It provides methods to move the snake and grow it when food is consumed.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance.
     * 
     * Initializes the snake with a default starting position and length.
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * 
     * Updates the snake's position based on the given direction.
     * The snake's body follows the head position.
     * 
     * @param direction The direction to move the snake.
     */
    void Move(Direction direction);

    /**
     * @brief Grows the snake by one segment.
     * 
     * Increases the snake's length by adding a new segment at the tail.
     * This method should be called when the snake consumes food.
     */
    void Grow();

    /**
     * @brief Gets the current position of the snake's head.
     * 
     * @return The position of the snake's head as a pair of integers.
     */
    Position GetHeadPosition() const;

    /**
     * @brief Gets the current length of the snake.
     * 
     * @return The number of segments in the snake.
     */
    size_t GetLength() const;

    /**
     * @brief Sets the initial position of the snake.
     * 
     * @param position The new position for the snake's head.
     */
    void SetPosition(const Position& position);

private:
    std::vector<Position> body_;  ///< Stores the positions of all snake segments
    Direction current_direction_; ///< The current direction of movement
};

#endif // SNAKE_H