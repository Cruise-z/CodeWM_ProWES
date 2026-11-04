#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

/**
 * @brief Represents the snake entity in the game.
 * The snake has a position, direction, and can grow when consuming food.
 */
class Snake {
public:
    /**
     * @brief Constructs a new Snake instance with default position (0,0).
     */
    Snake();

    /**
     * @brief Moves the snake in the specified direction.
     * @param direction The direction vector to move the snake.
     */
    void Move(const std::vector<int>& direction);

    /**
     * @brief Grows the snake by adding a new segment at the tail.
     */
    void Grow();

    /**
     * @brief Gets the current position of the snake's head.
     * @return The position as a vector of integers [x, y].
     */
    std::vector<int> GetPosition() const;

    /**
     * @brief Sets the position of the snake's head.
     * @param position The new position as a vector of integers [x, y].
     */
    void SetPosition(const std::vector<int>& position);

private:
    std::vector<int> position_;  ///< Current position of the snake's head
    std::vector<std::vector<int>> body_;  ///< Full body segments of the snake
    std::vector<int> direction_;  ///< Current movement direction of the snake
};

#endif // SNAKE_H