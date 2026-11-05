#include "Snake.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance.
 * 
 * Initializes the snake with a default position and direction.
 */
Snake::Snake() 
    : direction_(Direction::RIGHT),
      body_({{default_x_, default_y_}, {default_x_ - 1, default_y_}, {default_x_ - 2, default_y_}}) {
}

/**
 * @brief Moves the snake one step in its current direction.
 * 
 * Updates the snake's position based on its current direction.
 * The snake grows when it consumes food, which is handled by the grow() method.
 */
void Snake::move() {
    if (body_.empty()) return;
    
    // Get the current head position
    auto head = body_.front();
    
    // Calculate new head position based on direction
    switch (direction_) {
        case Direction::UP:
            head.second -= 1;
            break;
        case Direction::DOWN:
            head.second += 1;
            break;
        case Direction::LEFT:
            head.first -= 1;
            break;
        case Direction::RIGHT:
            head.first += 1;
            break;
    }
    
    // Insert new head at the beginning
    body_.insert(body_.begin(), head);
    
    // Remove the tail (unless we're growing)
    body_.pop_back();
}

/**
 * @brief Makes the snake grow by one segment.
 * 
 * Increases the snake's length by adding a new segment at the tail.
 * This method should be called when the snake consumes food.
 */
void Snake::grow() {
    if (body_.empty()) return;
    
    // Get the current tail position
    auto tail = body_.back();
    
    // Add new segment at the tail position
    body_.push_back(tail);
}

/**
 * @brief Sets the snake's current direction.
 * 
 * @param direction The new direction for the snake to move.
 */
void Snake::setDirection(Direction direction) {
    // Prevent 180-degree turns (can't reverse direction directly)
    if ((direction_ == Direction::UP && direction == Direction::DOWN) ||
        (direction_ == Direction::DOWN && direction == Direction::UP) ||
        (direction_ == Direction::LEFT && direction == Direction::RIGHT) ||
        (direction_ == Direction::RIGHT && direction == Direction::LEFT)) {
        return;
    }
    
    direction_ = direction;
}

/**
 * @brief Gets the snake's current direction.
 * 
 * @return The current direction of the snake.
 */
Snake::Direction Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Gets the snake's head position.
 * 
 * @return The coordinates of the snake's head position.
 */
std::pair<int, int> Snake::getPosition() const {
    if (body_.empty()) {
        return {0, 0};
    }
    return body_.front();
}

/**
 * @brief Sets the snake's head position.
 * 
 * @param position The new head position coordinates.
 */
void Snake::setPosition(std::pair<int, int> position) {
    if (body_.empty()) {
        body_.push_back(position);
    } else {
        body_.front() = position;
    }
}

/**
 * @brief Gets the snake's body segments.
 * 
 * @return Vector containing all body segment positions.
 */
const std::vector<std::pair<int, int>>& Snake::getBody() const {
    return body_;
}