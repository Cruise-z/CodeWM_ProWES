#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include "Map.h"

/// @brief Represents a snake in the game
class Snake {
public:
    /// @brief Construct a new Snake object
    Snake();

    /// @brief Move the snake one step in its current direction
    void Move();

    /// @brief Grow the snake by one segment
    void Grow();

    /// @brief Get the current length of the snake
    /// @return The length of the snake
    int GetLength() const;

    /// @brief Get the head position of the snake
    /// @return The head position as a coordinate
    std::pair<int, int> GetHeadPosition() const;

    /// @brief Get all body segments of the snake
    /// @return Vector of body segment coordinates
    const std::vector<std::pair<int, int>>& GetBody() const;

    /// @brief Set the direction of the snake
    /// @param direction The new direction (UP, DOWN, LEFT, RIGHT)
    void SetDirection(int direction);

    /// @brief Get the current direction of the snake
    /// @return The current direction
    int GetDirection() const;

private:
    std::vector<std::pair<int, int>> body_; ///< The body segments of the snake
    int direction_; ///< The current direction of the snake (UP=0, DOWN=1, LEFT=2, RIGHT=3)
    static const int UP = 0;
    static const int DOWN = 1;
    static const int LEFT = 2;
    static const int RIGHT = 3;
};

#endif // SNAKE_H