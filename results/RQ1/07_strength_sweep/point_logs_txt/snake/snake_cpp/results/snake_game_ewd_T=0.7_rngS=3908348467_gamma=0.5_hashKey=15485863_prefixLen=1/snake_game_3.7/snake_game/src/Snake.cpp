#include "Snake.h"

/**
 * @brief Construct a new Snake object
 */
Snake::Snake()
    : position_({0, 0}),
      direction_({1, 0}),
      body_{{0, 0}} {
}

/**
 * @brief Get the current position of the snake's head
 * 
 * @return std::pair<int, int> Position of the snake's head
 */
std::pair<int, int> Snake::getPosition() const {
    return position_;
}

/**
 * @brief Set the position of the snake's head
 * 
 * @param position New position for the snake's head
 */
void Snake::setPosition(const std::pair<int, int>& position) {
    position_ = position;
    // Update the body to match the new head position
    if (!body_.empty()) {
        body_[0] = position_;
    }
}

/**
 * @brief Get the direction the snake is moving
 * 
 * @return std::pair<int, int> Direction vector (e.g., {1, 0} for right)
 */
std::pair<int, int> Snake::getDirection() const {
    return direction_;
}

/**
 * @brief Set the direction the snake is moving
 * 
 * @param direction New direction vector
 */
void Snake::setDirection(const std::pair<int, int>& direction) {
    direction_ = direction;
}

/**
 * @brief Move the snake one step in its current direction
 * 
 * Updates the snake's head position based on its current direction.
 */
void Snake::move() {
    // Calculate new head position
    int new_x = position_.first + direction_.first;
    int new_y = position_.second + direction_.second;
    
    // Update head position
    position_ = {new_x, new_y};
    
    // Update body: shift all positions down one slot and put new head position at front
    if (!body_.empty()) {
        // Shift all body segments one position back
        for (size_t i = body_.size() - 1; i > 0; --i) {
            body_[i] = body_[i-1];
        }
        // Place new head position at the front
        body_[0] = position_;
    } else {
        // First segment added to empty body
        body_.push_back(position_);
    }
}

/**
 * @brief Grow the snake by adding a new segment at the tail
 * 
 * This method adds a new segment to the snake, typically called when
 * the snake consumes food.
 */
void Snake::grow() {
    // Add a new segment at the tail (last element)
    if (!body_.empty()) {
        body_.push_back(body_.back());
    } else {
        // Handle case where body is empty (should not happen normally)
        body_.push_back(position_);
    }
}

/**
 * @brief Get the length of the snake
 * 
 * @return int Number of segments in the snake
 */
int Snake::getLength() const {
    return static_cast<int>(body_.size());
}