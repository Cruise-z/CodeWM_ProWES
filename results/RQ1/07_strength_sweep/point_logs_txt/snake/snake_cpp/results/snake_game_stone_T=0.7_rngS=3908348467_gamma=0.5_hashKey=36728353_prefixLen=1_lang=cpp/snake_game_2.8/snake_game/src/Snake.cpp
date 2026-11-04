#include "Snake.h"
#include <stdexcept>

/**
 * @brief Construct a new Snake object.
 * 
 * Initializes the snake with a default position and direction.
 */
Snake::Snake()
    : head_position_(Point(10, 10)),
      direction_(Direction::RIGHT),
      body_(),
      length_(1) {
}

/**
 * @brief Move the snake in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake's body follows the head position.
 */
void Snake::move() {
    // Save current head position as the new body segment
    body_.push_back(head_position_);
    
    // Move head according to current direction
    switch (direction_) {
        case Direction::UP:
            head_position_.y--;
            break;
        case Direction::DOWN:
            head_position_.y++;
            break;
        case Direction::LEFT:
            head_position_.x--;
            break;
        case Direction::RIGHT:
            head_position_.x++;
            break;
    }
    
    // Remove the last body segment if the snake hasn't grown
    if (body_.size() > static_cast<size_t>(length_)) {
        body_.erase(body_.begin());
    }
}

/**
 * @brief Grow the snake by adding a new segment.
 * 
 * Increases the snake's length by one segment. The new segment is added
 * at the tail position.
 */
void Snake::grow() {
    length_++;
}

/**
 * @brief Get the current position of the snake's head.
 * 
 * @return Point representing the head position
 */
Point Snake::getPosition() const {
    return head_position_;
}

/**
 * @brief Set the position of the snake's head.
 * 
 * @param position New head position
 */
void Snake::setPosition(const Point& position) {
    head_position_ = position;
}

/**
 * @brief Get the current direction of the snake.
 * 
 * @return Direction enum value
 */
Direction Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Set the direction of the snake.
 * 
 * @param direction New direction
 */
void Snake::setDirection(const Direction& direction) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((direction == Direction::UP && direction_ != Direction::DOWN) ||
        (direction == Direction::DOWN && direction_ != Direction::UP) ||
        (direction == Direction::LEFT && direction_ != Direction::RIGHT) ||
        (direction == Direction::RIGHT && direction_ != Direction::LEFT)) {
        direction_ = direction;
    }
}

/**
 * @brief Get the current length of the snake.
 * 
 * @return int representing the snake length
 */
int Snake::getLength() const {
    return length_;
}