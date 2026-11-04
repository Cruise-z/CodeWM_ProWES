#include "Snake.h"
#include <algorithm>

/**
 * @brief Construct a new Snake object
 */
Snake::Snake() : head_(0, 0), current_direction_(Direction::RIGHT) {
    // Initialize the snake with a single segment at the starting position
    body_.push_back(head_);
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
    // Update the body to match the new head position
    if (!body_.empty()) {
        body_[0] = head_;
    }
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
    
    // Update body segments
    if (!body_.empty()) {
        // Shift all body segments to follow the head
        for (size_t i = body_.size() - 1; i > 0; --i) {
            body_[i] = body_[i-1];
        }
        // Update the first body segment to previous head position
        body_[0] = old_head;
    }
    
    // Update current direction
    current_direction_ = direction;
}

/**
 * @brief Grow the snake by adding a new segment at the tail
 */
void Snake::grow() {
    // Add a new segment at the tail position
    if (!body_.empty()) {
        // The new segment should be at the same position as the last segment
        Position tail = body_.back();
        body_.push_back(tail);
    } else {
        // If body is empty, add one segment at the head position
        body_.push_back(head_);
    }
}

/**
 * @brief Get the length of the snake
 * @return Current length of the snake
 */
size_t Snake::getLength() const {
    return body_.size();
}