#ifndef SNAKE_H
#define SNAKE_H

#include <vector>
#include <utility>

/// @brief Represents a point in the game grid
using Point = std::pair<int, int>;

/// @brief Snake entity representing the player's snake
/// This class manages the snake's position, direction, and growth logic
class Snake {
public:
    /// @brief Construct a new Snake object with default starting position and direction
    Snake();

    /// @brief Move the snake one step in its current direction
    /// @return true if movement was successful, false if collision occurred
    bool move();

    /// @brief Grow the snake by adding a new segment at the tail
    void grow();

    /// @brief Set the direction of the snake
    /// @param direction New direction for the snake (UP, DOWN, LEFT, RIGHT)
    void setDirection(int direction);

    /// @brief Get the current position of the snake's head
    /// @return Position of the snake's head as a Point
    Point getHeadPosition() const;

    /// @brief Get all positions occupied by the snake
    /// @return Vector of Points representing all snake segments
    std::vector<Point> getPositions() const;

    /// @brief Check if the snake collides with itself
    /// @return true if snake collides with itself, false otherwise
    bool collidesWithSelf() const;

private:
    /// @brief Current direction of the snake (1=UP, 2=DOWN, 3=LEFT, 4=RIGHT)
    int direction_;

    /// @brief Vector of points representing the snake's body segments
    std::vector<Point> positions_;

    /// @brief Default starting position for the snake
    static const Point kDefaultStartPos_;

    /// @brief Default starting direction for the snake
    static const int kDefaultDirection_;
};

#endif // SNAKE_H