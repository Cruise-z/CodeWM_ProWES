#include "Snake.h"
#include <algorithm>

/**
 * @brief Constructs a new Snake instance with default position (0,0).
 */
Snake::Snake() 
    : position_({0, 0}),
      body_({{0, 0}}),
      direction_({0, 0}) {
}

/**
 * @brief Moves the snake in the specified direction.
 * @param direction The direction vector to move the snake.
 */
void Snake::Move(const std::vector<int>& direction) {
    // Update direction
    direction_ = direction;
    
    // Calculate new head position
    std::vector<int> new_head = {
        position_[0] + direction[0],
        position_[1] + direction[1]
    };
    
    // Update head position
    position_ = new_head;
    
    // Add new head to body
    body_.insert(body_.begin(), position_);
    
    // Remove tail (unless growing)
    if (body_.size() > 1) {
        body_.pop_back();
    }
}

/**
 * @brief Grows the snake by adding a new segment at the tail.
 */
void Snake::Grow() {
    // Simply add a new segment at the tail position
    // The tail position is the last element in body_
    if (!body_.empty()) {
        body_.push_back(body_.back());
    }
}

/**
 * @brief Gets the current position of the snake's head.
 * @return The position as a vector of integers [x, y].
 */
std::vector<int> Snake::GetPosition() const {
    return position_;
}

/**
 * @brief Sets the position of the snake's head.
 * @param position The new position as a vector of integers [x, y].
 */
void Snake::SetPosition(const std::vector<int>& position) {
    position_ = position;
    body_.clear();
    body_.push_back(position_);
}