#include "Snake.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object
 */
Snake::Snake()
    : head_(0, 0),
      body_(),
      current_direction_(Direction::RIGHT) {
}

/**
 * @brief Get the current position of the snake's head
 * @return Position of the snake's head
 */
Position Snake::getPosition() const {
    return head_;
}

/**
 * @brief Set the position of the snake's head
 * @param pos New position for the snake's head
 */
void Snake::setPosition(const Position& pos) {
    head_ = pos;
}

/**
 * @brief Move the snake in the specified direction
 * @param direction Direction to move the snake
 */
void Snake::move(Direction direction) {
    // Store current head position for body movement
    Position old_head = head_;
    
    // Update head position based on direction
    switch (direction) {
        case Direction::UP:
            head_.y--;
            break;
        case Direction::DOWN:
            head_.y++;
            break;
        case Direction::LEFT:
            head_.x--;
            break;
        case Direction::RIGHT:
            head_.x++;
            break;
    }
    
    // Update body positions (if snake has any body segments)
    if (!body_.empty()) {
        // Move each body segment to the position of the previous segment
        for (size_t i = body_.size(); i > 0; --i) {
            if (i == 1) {
                body_[0] = old_head;  // First body segment takes old head position
            } else {
                body_[i-1] = body_[i-2];  // Other segments take previous segment's old position
            }
        }
    }
    
    // Update current direction
    current_direction_ = direction;
}

/**
 * @brief Grow the snake by adding a segment at the tail
 */
void Snake::grow() {
    // If snake has no body, add first segment at head position
    if (body_.empty()) {
        body_.push_back(head_);
    } else {
        // Add new segment at the end of the body
        body_.push_back(body_.back());
    }
}

/**
 * @brief Get the length of the snake
 * @return Current length of the snake
 */
size_t Snake::getLength() const {
    // Length equals head + body segments
    return 1 + body_.size();
}