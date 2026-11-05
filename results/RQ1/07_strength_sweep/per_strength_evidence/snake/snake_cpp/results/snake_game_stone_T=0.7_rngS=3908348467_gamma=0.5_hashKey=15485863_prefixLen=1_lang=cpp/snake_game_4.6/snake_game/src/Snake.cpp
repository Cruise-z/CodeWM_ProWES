#include "Snake.h"
#include <utility>

/**
 * @brief Constructs a new Snake object with default position and direction.
 */
Snake::Snake()
    : position_({0, 0}), direction_(Direction::RIGHT) {}

/**
 * @brief Gets the current position of the snake's head.
 * @return Position as a pair of integers (x, y).
 */
std::pair<int, int> Snake::getPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the snake's head.
 * @param position New position as a pair of integers (x, y).
 */
void Snake::setPosition(const std::pair<int, int>& position) {
    position_ = position;
}

/**
 * @brief Gets the current direction of the snake.
 * @return Direction enum value.
 */
Snake::Direction Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Sets the direction of the snake.
 * @param direction New direction enum value.
 */
void Snake::setDirection(Direction direction) {
    direction_ = direction;
}

/**
 * @brief Moves the snake one step in its current direction.
 * Updates the position of the snake's head.
 */
void Snake::move() {
    switch (direction_) {
        case Direction::UP:
            position_.second--;
            break;
        case Direction::DOWN:
            position_.second++;
            break;
        case Direction::LEFT:
            position_.first--;
            break;
        case Direction::RIGHT:
            position_.first++;
            break;
    }
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 * The new segment is added at the position of the last segment.
 */
void Snake::grow() {
    // In a more complex implementation, this would add a new segment
    // For now, we just keep the same position (simplified behavior)
    // In a real game, we'd track the full body segments
}